package com.dreamaway.api.service.implementations;

import com.dreamaway.api.dto.Request.HotelIdRequestDto;
import com.dreamaway.api.dto.Request.ListPropertyStepRequestDto;
import com.dreamaway.api.dto.Request.RoomRequestDto;
import com.dreamaway.api.dto.Request.UserNameRequestDto;
import com.dreamaway.api.dto.Response.*;
import com.dreamaway.api.entity.*;
import com.dreamaway.api.enums.HotelStatus;
import com.dreamaway.api.enums.HotelStep;
import com.dreamaway.api.mapper.AmenitiesMapper;
import com.dreamaway.api.mapper.HotelMapper;
import com.dreamaway.api.mapper.RoomMapper;
import com.dreamaway.api.repository.HotelRepository;
import com.dreamaway.api.repository.UserRepository;
import com.dreamaway.api.service.interfaces.IFileUploadService;
import com.dreamaway.api.service.interfaces.IHotelService;
import com.dreamaway.api.utils.AppUtil;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class HotelService implements IHotelService {

    private final HotelRepository hotelRepository;
    private final UserRepository userRepository;
    private final HotelMapper hotelMapper;
    private final AmenitiesMapper amenitiesMapper;
    private final RoomMapper roomMapper;
    private final IFileUploadService fileUploadService;

    public HotelService(
            HotelRepository hotelRepository,
            UserRepository userRepository,
            HotelMapper hotelMapper,
            AmenitiesMapper amenitiesMapper,
            RoomMapper roomMapper,
            IFileUploadService fileUploadService) {
        this.hotelRepository = hotelRepository;
        this.userRepository = userRepository;
        this.hotelMapper = hotelMapper;
        this.amenitiesMapper = amenitiesMapper;
        this.roomMapper = roomMapper;
        this.fileUploadService = fileUploadService;
    }

    @Override
    public List<FetchPropertyInfoResponseDto> fetchPropertyDrafts(UserNameRequestDto userNameRequestDto) {
        User user = userRepository.findByUserName(userNameRequestDto.getUserName());
        if (user == null) {
            throw new UsernameNotFoundException("Username not found");
        }
        List<Hotel> draftedHotels = hotelRepository.findByOwnerAndStatus(user, HotelStatus.DRAFT);
        return hotelMapper.toFetchPropertyDraftsResponseDto(draftedHotels);
    }

    @Override
    public void deleteDraft(HotelIdRequestDto hotelIdRequestDto) {
        Hotel hotel = hotelRepository.findByIdAndStatus(hotelIdRequestDto.getHotelId(), HotelStatus.DRAFT)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
        hotelRepository.delete(hotel);
    }

    @Override
    public List<FetchPropertyInfoResponseDto> fetchPendingProperties(UserNameRequestDto userNameRequestDto) {
        User user = userRepository.findByUserName(userNameRequestDto.getUserName());
        if (user == null) {
            throw new UsernameNotFoundException("Username not found");
        }
        List<Hotel> pendingHotels = hotelRepository.findByOwnerAndStatus(user, HotelStatus.PENDING);
        return hotelMapper.toFetchPropertyDraftsResponseDto(pendingHotels);
    }

    @Override
    public void deletePendingProperty(HotelIdRequestDto hotelIdRequestDto) {
        Hotel hotel = hotelRepository.findByIdAndStatus(hotelIdRequestDto.getHotelId(), HotelStatus.PENDING)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
        hotelRepository.delete(hotel);
    }

    @Override
    public String fetchHotelStepNumber(HotelIdRequestDto hotelIdRequestDto) {
        Hotel hotel = hotelRepository.findById(hotelIdRequestDto.getHotelId())
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
        HotelStep step = hotel.getStep();
        return step != null ? step.toString() : null;
    }

    @Override
    public Long submitListPropertyStepOne(ListPropertyStepRequestDto listPropertyStepRequestDto) {
        User user = userRepository.findByUserName(listPropertyStepRequestDto.getUserName());
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }
        Hotel hotel;
        Long hotelId = listPropertyStepRequestDto.getHotelId();
        if (hotelId == null) {
            hotel = hotelMapper.toEntity(listPropertyStepRequestDto, user);
        } else {
            hotel = hotelRepository.findById(hotelId).orElseThrow(() -> new RuntimeException("Hotel not found"));
            hotel.setPropertyType(listPropertyStepRequestDto.getPropertyType());
        }
        hotelRepository.save(hotel);
        return hotel.getId();
    }

    @Override
    public ListPropertyStepOneFormDataResponseDto getStepOneData(HotelIdRequestDto hotelIdRequestDto) {
        Hotel hotel = hotelRepository.findById(hotelIdRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        return hotelMapper.toListPropertyStepOneFormDataDto(hotel);
    }

    @Override
    public void submitListPropertyStepTwo(ListPropertyStepRequestDto listPropertyStepRequestDto) {
        Hotel hotel = hotelRepository.findById(listPropertyStepRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        hotel.setName(listPropertyStepRequestDto.getName());
        hotel.setRating(listPropertyStepRequestDto.getRating());
        hotel.setCountryCode(listPropertyStepRequestDto.getCountryCode());
        hotel.setMobileNumber(listPropertyStepRequestDto.getMobileNumber());
        hotel.setCity(listPropertyStepRequestDto.getCity());
        hotel.setPostalCode(listPropertyStepRequestDto.getPostalCode());
        hotel.setAddress(listPropertyStepRequestDto.getAddress());
        hotel.setStep(
                hotel.getStep() == null || HotelStep.STEP_2.getValue() > hotel.getStep().getValue() ? HotelStep.STEP_2 : hotel.getStep()
        );
        hotelRepository.save(hotel);
    }

    @Override
    public ListPropertyStepTwoFormDataResponseDto getStepTwoData(HotelIdRequestDto hotelIdRequestDto) {
        Hotel hotel = hotelRepository.findById(hotelIdRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        return hotelMapper.toListPropertyStepTwoFormDataDto(hotel);
    }

    @Override
    public void submitListPropertyStepThree(ListPropertyStepRequestDto listPropertyStepRequestDto) {
        Hotel hotel = hotelRepository.findById(listPropertyStepRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        Amenities amenities = amenitiesMapper.toEntity(listPropertyStepRequestDto);
        hotel.setAmenities(amenities);
        hotel.setStep(
                hotel.getStep() == null || HotelStep.STEP_3.getValue() > hotel.getStep().getValue() ? HotelStep.STEP_3 : hotel.getStep()
        );
        hotelRepository.save(hotel);
    }

    @Override
    public ListPropertyStepThreeFormDataResponseDto getStepThreeData(HotelIdRequestDto hotelIdRequestDto) {
        Hotel hotel = hotelRepository.findById(hotelIdRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        return hotelMapper.toListPropertyStepThreeFormDataDto(hotel);
    }

    @Override
    public void submitListPropertyStepFour(ListPropertyStepRequestDto listPropertyStepRequestDto) {
        Hotel hotel = hotelRepository.findById(listPropertyStepRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        List<RoomRequestDto> roomRequestDtos = listPropertyStepRequestDto.getRooms();
        List<Room> rooms = roomRequestDtos.stream()
                .map(roomRequestDto -> {
                    List<File> images = roomRequestDto.getImages()
                            .stream()
                            .map(image -> {
                                String destinationFilePath = Objects.requireNonNull(image.getOriginalFilename()).replaceAll("\\s+", "_");
                                destinationFilePath = AppUtil.generateUniqueId() + "-" + destinationFilePath;
                                try {
                                    return fileUploadService.uploadFile(image, destinationFilePath, false);
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            })
                            .collect(Collectors.toCollection(ArrayList::new));
                    return roomMapper.toEntity(roomRequestDto, images);
                })
                .collect(Collectors.toCollection(ArrayList::new));
        List<File> oldImageFiles = new ArrayList<>();
        if (hotel.getRooms() != null)
            hotel.getRooms()
                    .forEach(room -> {
                        oldImageFiles.addAll(room.getImages());
                    });
        hotel.getRooms().clear();
        hotel.getRooms().addAll(rooms);
        hotel.setStep(
                hotel.getStep() == null || HotelStep.STEP_4.getValue() > hotel.getStep().

                        getValue() ? HotelStep.STEP_4 : hotel.getStep()
        );
        hotelRepository.save(hotel);
        fileUploadService.deleteFiles(oldImageFiles, false);
    }

    @Override
    public Map<String, ListPropertyStepFourFormDataResponseDto> getStepFourData(HotelIdRequestDto hotelIdRequestDto) {
        Hotel hotel = hotelRepository.findById(hotelIdRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        return hotelMapper.toListPropertyStepFourFormDataDto(hotel, fileUploadService);
    }

    @Override
    public void submitListPropertyStepFive(ListPropertyStepRequestDto listPropertyStepRequestDto) {
        Hotel hotel = hotelRepository.findById(listPropertyStepRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        List<File> oldImages = new ArrayList<>(hotel.getImages());
        List<File> newImages = listPropertyStepRequestDto.getImages().stream()
                .map(image -> {
                    String destinationFilePath = Objects.requireNonNull(image.getOriginalFilename()).replaceAll("\\s+", "_");
                    destinationFilePath = AppUtil.generateUniqueId() + "-" + destinationFilePath;
                    try {
                        return fileUploadService.uploadFile(image, destinationFilePath, false);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                })
                .collect(Collectors.toCollection(ArrayList::new));
        hotel.getImages().clear();
        hotel.getImages().addAll(newImages);
        hotel.setStep(
                hotel.getStep() == null || HotelStep.STEP_5.getValue() > hotel.getStep().

                        getValue() ? HotelStep.STEP_5 : hotel.getStep()
        );
        hotelRepository.save(hotel);
        fileUploadService.deleteFiles(oldImages, false);
    }

    @Override
    public ListPropertyStepFiveFormDataResponseDto getStepFiveData(HotelIdRequestDto hotelIdRequestDto) {
        Hotel hotel = hotelRepository.findById(hotelIdRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        return hotelMapper.toListPropertyStepFiveFormDataDto(hotel, fileUploadService);
    }

    @Override
    public void submitListPropertyStepSix(ListPropertyStepRequestDto listPropertyStepRequestDto, boolean updateDocument) {
        Hotel hotel = hotelRepository.findById(listPropertyStepRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        File oldFile = null;
        if (updateDocument) {
            oldFile = hotel.getPolicyDocument();
            MultipartFile policyDoc = listPropertyStepRequestDto.getPolicyDocument();
            String destinationFilePath = Objects.requireNonNull(policyDoc.getOriginalFilename()).replaceAll("\\s+", "_");
            destinationFilePath = AppUtil.generateUniqueId() + "-" + destinationFilePath;
            File newFile = null;
            try {
                newFile = fileUploadService.uploadFile(policyDoc, destinationFilePath);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            hotel.setPolicyDocument(newFile);
        }
        hotel.setCheckInTime(listPropertyStepRequestDto.getCheckInTime());
        hotel.setCheckOutTime(listPropertyStepRequestDto.getCheckOutTime());
        hotel.setCancellationPolicy(listPropertyStepRequestDto.getCancellationPolicy());
        hotel.setStep(
                hotel.getStep() == null || HotelStep.STEP_6.getValue() > hotel.getStep().

                        getValue() ? HotelStep.STEP_6 : hotel.getStep()
        );
        hotelRepository.save(hotel);
        if (oldFile != null) {
            try {
                fileUploadService.deleteFile(oldFile, false);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public ListPropertyStepSixFormDataResponseDto getStepSixData(HotelIdRequestDto hotelIdRequestDto) {
        Hotel hotel = hotelRepository.findById(hotelIdRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        return hotelMapper.toListPropertyStepSixFormDataDto(hotel, fileUploadService);
    }

    @Override
    public void submitListPropertyStepSeven(ListPropertyStepRequestDto listPropertyStepRequestDto) {
        Hotel hotel = hotelRepository.findById(listPropertyStepRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        hotel.setAccountNumber(listPropertyStepRequestDto.getAccountNumber());
        hotel.setIfscCode(listPropertyStepRequestDto.getIfscCode());
        hotel.setBankName(listPropertyStepRequestDto.getBankName());
        hotel.setStep(HotelStep.STEP_7);
        hotel.setStatus(HotelStatus.PENDING);
        hotelRepository.save(hotel);
    }

    @Override
    public ListPropertyStepSevenFormDataResponseDto getStepSevenData(HotelIdRequestDto hotelIdRequestDto) {
        Hotel hotel = hotelRepository.findById(hotelIdRequestDto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        return hotelMapper.toListPropertyStepSevenFormDataDto(hotel);
    }

    @Override
    public DraftAndPendingPropertiesCountResponseDto fetchDraftAndPendingPropertiesCount(UserNameRequestDto userNameRequestDto) {
        User user = userRepository.findByUserName(userNameRequestDto.getUserName());
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }
        Long draftsCount = hotelRepository.countByOwnerAndStatus(user, HotelStatus.DRAFT);
        Long pendingCount = hotelRepository.countByOwnerAndStatus(user, HotelStatus.PENDING);
        return hotelMapper.toDraftAndPendingPropertiesCountResponseDto(draftsCount, pendingCount);
    }

}

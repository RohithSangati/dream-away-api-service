package com.dreamaway.api.service.interfaces;

import com.dreamaway.api.dto.Request.HotelIdRequestDto;
import com.dreamaway.api.dto.Request.ListPropertyStepRequestDto;
import com.dreamaway.api.dto.Request.UserNameRequestDto;
import com.dreamaway.api.dto.Response.*;

import java.util.List;
import java.util.Map;

public interface IHotelService {

    public List<FetchPropertyInfoResponseDto> fetchPropertyDrafts(UserNameRequestDto userNameRequestDto);

    public void deleteDraft(HotelIdRequestDto hotelIdRequestDto);

    public List<FetchPropertyInfoResponseDto> fetchPendingProperties(UserNameRequestDto userNameRequestDto);

    public void deletePendingProperty(HotelIdRequestDto hotelIdRequestDto);

    public String fetchHotelStepNumber(HotelIdRequestDto hotelIdRequestDto);

    public Long submitListPropertyStepOne(ListPropertyStepRequestDto listPropertyStepRequestDto);

    public ListPropertyStepOneFormDataResponseDto getStepOneData(HotelIdRequestDto hotelIdRequestDto);

    public void submitListPropertyStepTwo(ListPropertyStepRequestDto listPropertyStepRequestDto);

    public ListPropertyStepTwoFormDataResponseDto getStepTwoData(HotelIdRequestDto hotelIdRequestDto);

    public void submitListPropertyStepThree(ListPropertyStepRequestDto listPropertyStepRequestDto);

    public ListPropertyStepThreeFormDataResponseDto getStepThreeData(HotelIdRequestDto hotelIdRequestDto);

    public void submitListPropertyStepFour(ListPropertyStepRequestDto listPropertyStepRequestDto);

    public Map<String, ListPropertyStepFourFormDataResponseDto> getStepFourData(HotelIdRequestDto hotelIdRequestDto);

    public void submitListPropertyStepFive(ListPropertyStepRequestDto listPropertyStepRequestDto);

    public ListPropertyStepFiveFormDataResponseDto getStepFiveData(HotelIdRequestDto hotelIdRequestDto);

    public void submitListPropertyStepSix(ListPropertyStepRequestDto listPropertyStepRequestDto,boolean updateDocument);

    public ListPropertyStepSixFormDataResponseDto getStepSixData(HotelIdRequestDto hotelIdRequestDto);

    public void submitListPropertyStepSeven(ListPropertyStepRequestDto listPropertyStepRequestDto);

    public ListPropertyStepSevenFormDataResponseDto getStepSevenData(HotelIdRequestDto hotelIdRequestDto);

    public DraftAndPendingPropertiesCountResponseDto fetchDraftAndPendingPropertiesCount(UserNameRequestDto userNameRequestDto);
}

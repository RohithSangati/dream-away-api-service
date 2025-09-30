package com.dreamaway.api.dto.Request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaginationRequestDto {

    private Integer page = 1;

    private Integer perPage = 10;

    private String sortColumn;

    private String sortDirection;

}

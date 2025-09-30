package com.dreamaway.api.dto.Response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DraftAndPendingPropertiesCountResponseDto {

    private Long drafts;

    private Long pendingApproval;

}

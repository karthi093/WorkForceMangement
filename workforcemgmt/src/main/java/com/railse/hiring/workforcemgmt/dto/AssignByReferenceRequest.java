package com.railse.hiring.workforcemgmt.dto;

import com.railse.hiring.workforcemgmt.common.enums.ReferenceType;
import lombok.Data;

@Data
public class AssignByReferenceRequest {
    private Long referenceId;
    private ReferenceType referenceType;
    private Long assigneeId;
}

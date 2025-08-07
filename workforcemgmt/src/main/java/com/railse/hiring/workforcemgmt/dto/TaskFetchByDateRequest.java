package com.railse.hiring.workforcemgmt.dto;

import lombok.Data;

import java.util.List;
@Data
public class TaskFetchByDateRequest {
    private Long startDate;
    private Long endDate;
    private List<Long> assigneeIds;
}

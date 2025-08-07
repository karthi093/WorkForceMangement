package com.railse.hiring.workforcemgmt.common.enums.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response<T> {
    private T data;
    private Pagination pagination;
    private ResponseStatus status;

    public Response(T data) {
        this.data = data;
        this.status = new ResponseStatus(200, "Success");
    }

    public Response(T data, Pagination pagination, ResponseStatus status) {
        this.data = data;
        this.pagination = pagination;
        this.status = status;
    }
}

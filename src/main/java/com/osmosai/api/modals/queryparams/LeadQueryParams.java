package com.osmosai.api.modals.queryparams;


import java.util.List;

public class LeadQueryParams {

    private int page;
    private int PageSize;

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getPageSize() {
        return PageSize;
    }

    public void setPageSize(int pageSize) {
        PageSize = pageSize;
    }
}

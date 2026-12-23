package com.taskdesk.dto;

import com.taskdesk.model.Task;

import java.util.List;

public class TaskPageResponse {
    private List<Task> content;
    private int page;
    private int size;
    private long totalElements;
    private long totalPages;
    private boolean hasNext;

    public TaskPageResponse(List<Task> content, int page, int size, long totalElements, long totalPages, boolean hasNext) {
        this.content = content;
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.hasNext = hasNext;
    }

    public List<Task> getContent() {
        return content;
    }

    public void setContent(List<Task> content) {
        this.content = content;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(long totalElements) {
        this.totalElements = totalElements;
    }

    public long getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(long totalPages) {
        this.totalPages = totalPages;
    }

    public boolean isHasNext() {
        return hasNext;
    }

    public void setHasNext(boolean hasNext) {
        this.hasNext = hasNext;
    }
}

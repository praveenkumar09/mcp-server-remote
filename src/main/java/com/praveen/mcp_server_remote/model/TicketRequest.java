package com.praveen.mcp_server_remote.model;

public record TicketRequest(
        String issue,
        String username
) {
}
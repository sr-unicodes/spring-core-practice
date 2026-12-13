package com.practice.scopes_lifecycle;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope("prototype")
public class AuditToken {
    private final String tokenId;

    public AuditToken() {
        this.tokenId = UUID.randomUUID().toString().substring(0, 8);
    }

    public String getTokenId() {
        return tokenId;
    }

}

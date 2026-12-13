package com.practice.scopes_lifecycle;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;

@Component
public class OrderProcessor {
    private final ObjectProvider<AuditToken> tokenProvider;

    public OrderProcessor(ObjectProvider<AuditToken> tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    public void processOrder() {
        AuditToken freshToken = tokenProvider.getObject();
        System.out.println("Order processed with token: " + freshToken.getTokenId());
    }
}

package com.coherent.kyntra_auth_service.enums;


import lombok.Getter;

@Getter
public enum SsoProvider {

    GOOGLE("Google", "www.google.com"),
    LINKEDIN("LinkedIn", "www.linkedin.com"),
    SELF("Self", "self.com");

    private final String displayName;
    private final String url;

    SsoProvider(String displayName, String url) {
        this.displayName = displayName;
        this.url = url;
    }

}

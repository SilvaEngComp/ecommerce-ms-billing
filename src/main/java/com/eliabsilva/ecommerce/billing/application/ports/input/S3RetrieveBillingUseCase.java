package com.eliabsilva.ecommerce.billing.application.ports.input;

import java.net.URI;
import java.net.URISyntaxException;

public interface S3RetrieveBillingUseCase {
    public String getUrl(String fileName) throws URISyntaxException;
}

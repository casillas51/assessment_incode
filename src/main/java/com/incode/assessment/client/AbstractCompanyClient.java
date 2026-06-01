package com.incode.assessment.client;

import com.incode.assessment.dto.CompanyResponse;
import com.incode.assessment.dto.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Slf4j
public abstract class AbstractCompanyClient<T extends CompanyResponse> implements CompanyClient<T> {

    protected abstract WebClient getWebClient();

    protected abstract String getServiceName();

    protected abstract ParameterizedTypeReference<ApiResponse<List<T>>> getResponseType();

    @Override
    public ApiResponse<List<T>> searchCompanies(String query) {

        log.info("Calling free API query=[{}]", query);

        return getWebClient().get()
                .uri(uriBuilder -> uriBuilder.path(getServiceName())
                        .queryParam("query", query)
                        .build())
                .exchangeToMono(response -> {
                    HttpStatusCode status = response.statusCode();

                    if (status.is2xxSuccessful()) {
                        return response.bodyToMono(getResponseType());
                    }

                    if (status.value() == 404 || status.value() == 503) {
                        return response.bodyToMono(getResponseType());
                    }

                    return response.createException().flatMap(Mono::error);
                })
                .block();
    }
}

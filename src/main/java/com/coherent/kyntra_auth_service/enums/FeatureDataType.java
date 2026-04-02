package com.coherent.kyntra_auth_service.enums;

import lombok.Getter;


@Getter
public enum FeatureDataType {

    INTEGER,
    BOOLEAN,
    ACTION_LIMIT,
    LIST,
    DATE_RANGE,
    TIME_WINDOW,
    MONEY,
    FILE_SIZE,
    QUOTA_BUCKET,
    RATE_LIMIT,
    STRING,URL,
    JSON,
    UNLIMITED;

    }

package com.alexduzi.sensors.temperature.processing.api.config.web;

import io.hypersistence.tsid.TSID;
import org.springframework.core.convert.converter.Converter;

// esse converter é para converter o @PathVariable de string para TSID
// depois essa classe é registrada em WebConfig
public class StringToTSIDConverter implements Converter<String, TSID> {

    @Override
    public TSID convert(String source) {
        return TSID.from(source);
    }
}

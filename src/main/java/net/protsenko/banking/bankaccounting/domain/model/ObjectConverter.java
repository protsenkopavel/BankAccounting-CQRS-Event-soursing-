package net.protsenko.banking.bankaccounting.domain.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import lombok.SneakyThrows;
import tools.jackson.databind.ObjectMapper;

@Converter
public class ObjectConverter implements AttributeConverter<Object, String> {
    @SneakyThrows
    @Override
    public String convertToDatabaseColumn(Object o) {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.writeValueAsString(o);
    }

    @Override
    public Object convertToEntityAttribute(String s) {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.convertValue(s, Object.class);
    }
}

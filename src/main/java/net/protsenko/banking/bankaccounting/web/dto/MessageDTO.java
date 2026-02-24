package net.protsenko.banking.bankaccounting.web.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class MessageDTO {
    private String message;
    private Map<String, String> data;

    public MessageDTO(String message) {
        this.message = message;
    }

    public MessageDTO(String message, Map<String, String> data) {
        this.message = message;
        this.data = data;
    }
}

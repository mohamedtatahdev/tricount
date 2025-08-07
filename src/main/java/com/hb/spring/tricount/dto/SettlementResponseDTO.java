package com.hb.spring.tricount.dto;

public record SettlementResponseDTO(  Long id,
                                      String payer,
                                      String receiver,
                                      Double amount,
                                      Boolean paid,
                                      Long groupId) {
}

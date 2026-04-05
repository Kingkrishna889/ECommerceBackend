package com.krishEcom.ai.services;

import com.krishEcom.exception.ProductException;
import com.krishEcom.response.ApiResponse;

public interface AiChatBotService {

    ApiResponse aiChatBot(String prompt,Long productId,Long userId) throws ProductException;
}

package com.sagar.bfhl.service;

import com.sagar.bfhl.dto.RequestDTO;
import com.sagar.bfhl.dto.ResponseDTO;

public interface BfhlService {

    ResponseDTO process(RequestDTO request);

}

package com.sagar.bfhl.service.impl;

import com.sagar.bfhl.dto.RequestDTO;
import com.sagar.bfhl.dto.ResponseDTO;
import com.sagar.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {


    @Override
    public ResponseDTO process(RequestDTO request) {
        if (request == null || request.getData() == null) {

            throw new IllegalArgumentException("Input data cannot be null");

        }

        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        long sum = 0;

        StringBuilder allAlphabets = new StringBuilder();

        for (String item : request.getData()) {

            if(item.matches("-?\\d+")) {

                long number = Long.parseLong(item);

                sum += number;

                if (number % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }

            } else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                allAlphabets.append(item);

            } else {

                specialCharacters.add(item);

            }
        }

        ResponseDTO response = new ResponseDTO();

        response.setIs_success(true);

        // CHANGE THESE
        response.setUser_id("sagar_midha_14082003");
        response.setEmail("sagarmidha656@gmail.com");
        response.setRoll_number("2310991197");

        response.setEven_numbers(evenNumbers);
        response.setOdd_numbers(oddNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialCharacters);
        response.setSum(String.valueOf(sum));
        response.setConcat_string(createConcatString(allAlphabets.toString()));

        return response;
    }

    private String createConcatString(String input) {

        String reversed = new StringBuilder(input).reverse().toString();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < reversed.length(); i++) {

            char ch = reversed.charAt(i);

            if (i % 2 == 0) {
                result.append(Character.toUpperCase(ch));
            } else {
                result.append(Character.toLowerCase(ch));
            }

        }

        return result.toString();
    }
}
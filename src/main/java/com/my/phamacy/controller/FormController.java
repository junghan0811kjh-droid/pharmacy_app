package com.my.phamacy.controller;

import com.my.phamacy.Dto.KakaoApiResponseDto;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FormController {
    @GetMapping
    public String mainForm() {
        return "main";
    }

    @GetMapping("/output")
    public String outputForm() {
        return "output";
    }

    @PostMapping("/search")
    public String searchAddress(@RequestParam("address") String address) {
        KakaoApiResponseDto kakaoApiResponseDto = kakaoAddressSearchService.requestAddressSearch(address);
                log.info("결과 : " + kakaoApiResponseDto);
                // 결과 중 Documents만 빼서 dto 저장
                DocumentDto documentDto = kakaoApiResponseDto
                        .getDocumentList().get(0);
                log.info("도큐먼트 만 출력 : " + documentDto);
                return "output";
    }
}

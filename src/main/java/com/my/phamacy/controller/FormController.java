package com.my.phamacy.controller;

import com.my.phamacy.Dto.KakaoApiResponseDto;
import com.my.phamacy.service.KakaoAddressSerarchService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FormController {
    private final KakaoAddressSerarchService kakaoAddressSerarchService;

    public FormController(KakaoAddressSerarchService kakaoAddressSerarchService) {
        this.kakaoAddressSerarchService = kakaoAddressSerarchService;
    }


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
        // 1. 입력받은 주소로 위/경도 값 얻어오기
        KakaoApiResponseDto kakaoApiResponseDto = kakaoAddressSearchService.requestAddressSearch(address);
                log.info("결과 : " + kakaoApiResponseDto);
                // 결과 중 Documents만 빼서 dto 저장
                DocumentDto documentDto = kakaoApiResponseDto
                        .getDocumentList().get(0);
                log.info("도큐먼트 만 출력 : " + documentDto);

                // 2. 카카오 카테고리 서비스로 반경 1km 이하 약국정보 얻어오기
                KakaoApiResponseDto kakaoApiCategoryDto1 = kakaoCategorySearchService.resultCategorySearch(
                        documentDto.getLatitude(), documentDto.getLongitude());
                return "output";
    }
}

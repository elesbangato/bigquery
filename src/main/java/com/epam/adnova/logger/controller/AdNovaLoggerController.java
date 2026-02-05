package com.epam.adnova.logger.controller;

import com.epam.adnova.logger.dto.AdNovaLoggerRequestDto;
import com.epam.adnova.logger.dto.AdNovaLoggerResponseDto;
import com.epam.adnova.logger.dto.PlaybackEventResponseDto;
import com.epam.adnova.logger.service.LoggerProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/adnovalogger")
public class AdNovaLoggerController {

    @Autowired
    LoggerProcessService loggerProcessService;

    @PostMapping
    public ResponseEntity<AdNovaLoggerResponseDto> createLog(@RequestBody AdNovaLoggerRequestDto request) {
        AdNovaLoggerResponseDto adNovaResponseDto = new AdNovaLoggerResponseDto();
        try {
            List<PlaybackEventResponseDto> playbackResponses = loggerProcessService.process(request);
            adNovaResponseDto.setMessage("El proceso se realizo correctamente.");
            adNovaResponseDto.setStoreId(request.getStoreId());
            adNovaResponseDto.setScreenId(request.getScreenId());
            adNovaResponseDto.setSyncBatchAt(request.getSyncBatchAt());
            adNovaResponseDto.setPlaybackEvents(playbackResponses);
            return new ResponseEntity<>(adNovaResponseDto, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            adNovaResponseDto.setMessage("Ocurrio un error al realizar el proceso.");
            return new ResponseEntity<>(adNovaResponseDto, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}

package com.stockMaster;

import com.stockMaster.common.R;
import com.stockMaster.controller.CommonController;
import com.stockMaster.dto.DateDto;
import com.stockMaster.utils.AliOssUtil;
import com.stockMaster.vo.DateVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.mock.web.MockMultipartFile;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

public class CommonControllerTest {

    private CommonController controller;

    private AliOssUtil aliOssUtilMock;

    @BeforeEach
    void setUp() {
        aliOssUtilMock = Mockito.mock(AliOssUtil.class);
        controller = new CommonController(aliOssUtilMock);
    }

    @Test
    void testUpload_success() throws IOException {
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "test.txt",
                "text/plain",
                "image".getBytes()
        );
        when(aliOssUtilMock.upload(any(byte[].class), anyString()))
                .thenReturn("https://oss.example.com/test.txt");
        R<String> result = controller.upload(file);
        assertTrue(result.getSuccess());
        assertEquals("https://oss.example.com/test.txt",result.getData());
    }

    @Test
    void testUpload_failure() throws IOException {
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "test.txt",
                "text/plain",
                "image".getBytes()
        );

        when(aliOssUtilMock.upload(any(byte[].class), anyString()))
                .thenThrow(new UncheckedIOException(new IOException("Simulated failure")));


        R<String> result = controller.upload(file);

        assertFalse(result.getSuccess());
        assertEquals("File upload failed", result.getMessage());
    }

    @Test
    void testDateList_weekType() {
        DateDto dto = new DateDto();
        dto.setType(1); // test week
        dto.setYear(2025);
        R<List<DateVo>> result = controller.dateList(dto);
        assertNotNull(result);
        assertTrue(result.getSuccess());
        assertNotNull(result.getData());
    }

    @Test
    void testDateList_MonthType() {
        DateDto dto = new DateDto();
        dto.setType(2); // test month
        dto.setYear(2025);
        R<List<DateVo>> result = controller.dateList(dto);
        assertNotNull(result);
        assertTrue(result.getSuccess());
        assertNotNull(result.getData());
    }

    @Test
    void testDateList_YearType() {
        DateDto dto = new DateDto();
        dto.setType(3); // test year
        dto.setYear(2025);
        R<List<DateVo>> result = controller.dateList(dto);
        assertNotNull(result);
        assertTrue(result.getSuccess());
        assertNotNull(result.getData());
    }


}

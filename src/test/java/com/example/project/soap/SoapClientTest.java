```java
package com.example.project.soap;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.MessageFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertThrowsWithMessage;
import static org.junit.jupiter.api.Assertions.assertThrowsWithMessageMatching;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertThrowsWithMessage;
import static org.junit.jupiter.api.Assertions.assertThrowsWithMessageMatching;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertThrowsWithMessage;
import static org.junit.jupiter.api.Assertions.assertThrowsWithMessageMatching;

@ExtendWith(MockitoExtension.class)
@ExtendWith(SpringExtension.class)
public class SoapClientTest {

    private static final String SOAP_URL = "http://192.168.0.100:90/iclock/WebAPIService.asmx";
    private static final String SOAP_ACTION = "http://tempuri.org/GetTransactionsLog";
    private static final String USERNAME = "dummy";
    private static final String PASSWORD = "Dummy@123";
    private static final String SERIAL_NUMBER = "JJA1251900136";

    @Test
    public void testCallSoapValidDates() throws Exception {
        SoapClient soapClient = new SoapClient();
        SOAPMessage response = soapClient.callSoap("2022-01-01", "2022-01-31");
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        response.writeTo(bos);
        String soapResponse = bos.toString();
        Assertions.assertTrue(soapResponse.contains("GetTransactionsLogResponse"));
    }

    @Test
    public void testCallSoapNullFromDates() throws Exception {
        SoapClient soapClient = new SoapClient();
        Assertions.assertThrows(NullPointerException.class, () -> soapClient.callSoap(null, "2022-01-31"));
    }

    @Test
    public void testCallSoapNullToDates() throws Exception {
        SoapClient soapClient = new SoapClient();
        Assertions.assertThrows(NullPointerException.class, () -> soapClient.callSoap("2022-01-01", null));
    }

    @Test
    public void testBuildRequestValidDates() throws Exception {
        SoapClient soapClient = new SoapClient();
        SOAPMessage request = soapClient.buildRequest("2022-01-01", "2022-01-31");
        Assertions.assertNotNull(request);
    }

    @Test
    public void testBuildRequestNullFromDates() throws Exception {
        SoapClient soapClient = new SoapClient();
        Assertions.assertThrows(NullPointerException.class, () -> soapClient.buildRequest(null, "2022-01-31"));
    }

    @Test
    public void testBuildRequestNullToDates() throws Exception {
        SoapClient soapClient = new SoapClient();
        Assertions.assertThrows(NullPointerException.class, () -> soapClient.buildRequest("2022-01-01", null));
    }

    @Test
    public void testCallSoapEmptyDates() throws Exception {
        SoapClient soapClient = new SoapClient();
        Assertions.assertThrows(Exception.class, () -> soapClient.callSoap("", ""));
    }

    @Test
    public void testBuildRequestEmptyDates() throws Exception {
        SoapClient soapClient = new SoapClient();
        Assertions.assertThrows(Exception.class, () -> soapClient.buildRequest("", ""));
    }

    @Test
    public void testCallSoapInvalidDates() throws Exception {
        SoapClient soapClient = new SoapClient();
        Assertions.assertThrows(Exception.class, () -> soapClient.callSoap("2022-02-31", "2022-01-01"));
    }

    @Test
    public void testBuildRequestInvalidDates() throws Exception {
        SoapClient soapClient = new SoapClient();
        Assertions.assertThrows(Exception.class, () -> soapClient.buildRequest("2022-02-31", "2022-01-01"));
    }
}
```
package com.peoplepulse.tests.api;
import com.peoplepulse.config.Config;import io.restassured.RestAssured;import org.testng.annotations.BeforeClass;
public class ApiBase {@BeforeClass public void setup(){RestAssured.baseURI=Config.get("api.baseUrl");}}
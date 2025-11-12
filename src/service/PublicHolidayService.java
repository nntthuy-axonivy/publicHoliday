package service;

import ch.ivyteam.ivy.environment.Ivy;
import ch.ivyteam.ivy.process.call.SubProcessCall;
import ch.ivyteam.ivy.process.call.SubProcessCallResult;
import publicholiday.RequestData;
import publicholiday.UserRequest.UserRequestData;

public class PublicHolidayService {
  
  private static final PublicHolidayService instance = new PublicHolidayService();

  public static PublicHolidayService getInstance() {
    return instance;
  }
  
  public String getClientSecret() {
    RequestData data = new RequestData();
    data.setCountry("DE");
    data.setYear(2026);
    UserRequestData userRequestData = new UserRequestData();
    userRequestData.setRequest(data);
    SubProcessCallResult callResult = SubProcessCall.withPath("NagerService")
        .withStartName("call").withParam("userRequest", userRequestData).call();
    Ivy.log().fatal(callResult);
    return null;
  }
}

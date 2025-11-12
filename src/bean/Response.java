package bean;

import java.util.Date;

public class Response {
  private Date date;
  private String localName;
  private String name;

  public Date getDate() {
    return date;
  }

  public void setDate(Date date) {
    this.date = date;
  }

  public String getLocalName() {
    return localName;
  }

  public void setLocalName(String localName) {
    this.localName = localName;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Response(Date date, String localName, String name) {
    super();
    this.date = date;
    this.localName = localName;
    this.name = name;
  }


}

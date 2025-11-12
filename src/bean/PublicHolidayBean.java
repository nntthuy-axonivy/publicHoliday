package bean;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

@ViewScoped
@ManagedBean
public class PublicHolidayBean {

  public List<String> getCountries() {
    return new ArrayList<>(Arrays.asList("DE", "EN", "VN"));
  }

}

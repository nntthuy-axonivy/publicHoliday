package validator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.validator.FacesValidator;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;

import ch.ivyteam.ivy.cm.IContentManagementSystem;
import ch.ivyteam.ivy.environment.Ivy;

@FacesValidator("YearValidator")
public class EmailValidator implements Validator{

	private static final String EMAIL_PATTERN = "^[_A-Za-z0-9-]+(\\."
			+ "[_A-Za-z0-9-]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*"
			+ "(\\.[A-Za-z]{2,})$";
	
	private Pattern pattern = Pattern.compile(EMAIL_PATTERN);
	
	@Override
	public void validate(FacesContext arg0, UIComponent arg1, Object value) throws ValidatorException {
		Matcher matcher = pattern.matcher(String.valueOf(value));
		if (!matcher.matches() && value != null) {
			IContentManagementSystem cms = Ivy.cms();
			FacesMessage msg = new FacesMessage(
					cms.co("/ch.ivyteam.htmldialog/Form/Validation/mailValidationDetail"));
			msg.setSeverity(FacesMessage.SEVERITY_ERROR);
			throw new ValidatorException(msg);
		}
		
	}
	
//	@Override
//  public void validate(FacesContext arg0, UIComponent arg1, Object value) throws ValidatorException {
//    String field = (String) value;
//    if (field.trim().length() == 0) {
//      IContentManagementSystem cms = Ivy.cms();
//      FacesMessage msg = new FacesMessage(
//          cms.co("/ch.ivyteam.htmldialog/Form/Validation/requiredValidator"));
//      msg.setSeverity(FacesMessage.SEVERITY_ERROR);
//      throw new ValidatorException(msg);
//    }
//	}

}

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DocumentValidator{
	
	private static final Logger logger =
            LoggerFactory.getLogger(DocumentValidator.class);
	
	public ValidationResult validate(Document doc) {
    try {
        if (doc == null) {
			
			// FIX: Instead of throwing parent RuntimeException, throw more specific child exception i.e Validator exception
            throw new ValidationException("Document is null");
        }
        String content = doc.extractContent();
        if (content.isEmpty()) {
            throw new ValidationException("Empty content");
        }
        return runValidationRules(content);
 
	// FIX : also catch the validation exception
    } catch (ValidationException e) {
        logger.warn("Document validation failed: {}", e.getMessage());                    // issue 1
        // FIX : instead return null, return the object of    ValidationResult    						  // issue 2
		return ValidationResult.invalid(e.getMessage());		
    } catch (Exception e) {
          
        logger.error("Unexpected error while validating document", e);

        throw e;
		
        }
}
 
public void validateBatch(List<Document> docs) {
    for (Document doc : docs) {
        try {
            ValidationResult r = validate(doc);
			// FIX : 
            if (r.isValid() && r != null) {                  // issue 3
                saveResult(r);
            }
        } catch (Exception e) {
            // silent — swallowed completely    // issue 4
			// FIX : 
			logger.error("Error occured: ", e);
        }
    }
}
}

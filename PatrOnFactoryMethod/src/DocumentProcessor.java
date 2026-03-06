// =====================================================================
// PRODUCT INTERFACE
// Defines the contract that every concrete document processor must follow.
// Each country + document type combination implements this interface.
// =====================================================================

public interface DocumentProcessor {

    // Process the document file with the given format.
    // Returns a ProcessingResult with success/error details.
    ProcessingResult process(String fileName, String format);

    // Validates whether the given format is supported by this processor.
    boolean validate(String format);

    // Returns the document type handled by this processor.
    String getDocumentType();

    // Returns the country this processor belongs to.
    String getCountry();
}

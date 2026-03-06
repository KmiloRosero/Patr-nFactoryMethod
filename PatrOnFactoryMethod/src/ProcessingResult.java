import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// =====================================================================
// PROCESSING RESULT
// Value object returned by every DocumentProcessor.process() call.
// Carries success state, message, metadata, and a formatted timestamp.
// =====================================================================

public class ProcessingResult {

    private final boolean success;
    private final String  message;
    private final String  country;
    private final String  documentType;
    private final String  format;
    private final String  fileName;
    private final String  timestamp;

    public ProcessingResult(boolean success, String message,
                            String country, String documentType,
                            String format,  String fileName) {
        this.success      = success;
        this.message      = message;
        this.country      = country;
        this.documentType = documentType;
        this.format       = format;
        this.fileName     = fileName;
        this.timestamp    = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    // ---- Getters ----

    public boolean isSuccess()       { return success;      }
    public String  getMessage()      { return message;      }
    public String  getCountry()      { return country;      }
    public String  getDocumentType() { return documentType; }
    public String  getFormat()       { return format;       }
    public String  getFileName()     { return fileName;     }
    public String  getTimestamp()    { return timestamp;    }
}

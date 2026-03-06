import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


class BatchDocument {

    public final String country;
    public final String documentType;
    public final String fileName;
    public final String format;

    public BatchDocument(String country, String documentType,
                         String fileName, String format) {
        this.country      = country;
        this.documentType = documentType;
        this.fileName     = fileName;
        this.format       = format;
    }
}


public class BatchProcessor {

    // Registry: country name  →  its DocumentProcessorFactory
    private final Map<String, DocumentProcessorFactory> factories = new HashMap<>();

    public BatchProcessor() {
        factories.put("Colombia",  new ColombiaFactory());
        factories.put("Mexico",    new MexicoFactory());
        factories.put("Argentina", new ArgentinaFactory());
        factories.put("Chile",     new ChileFactory());
    }

    // Process a list of documents and return one result per document.
    public List<ProcessingResult> processBatch(List<BatchDocument> documents) {
        List<ProcessingResult> results = new ArrayList<>();

        for (BatchDocument doc : documents) {
            DocumentProcessorFactory factory = factories.get(doc.country);

            if (factory == null) {
                // Country not registered in the system
                results.add(new ProcessingResult(false,
                    "Pais '" + doc.country + "' no esta registrado en el sistema GlobalDocs.",
                    doc.country, doc.documentType, doc.format, doc.fileName));
            } else {
                results.add(factory.processDocument(
                    doc.documentType, doc.fileName, doc.format));
            }
        }

        return results;
    }

    // Expose a single factory for individual processing from the GUI.
    public DocumentProcessorFactory getFactory(String country) {
        return factories.get(country);
    }

    // Returns all registered country names for UI population.
    public String[] getRegisteredCountries() {
        return factories.keySet().stream().sorted().toArray(String[]::new);
    }
}

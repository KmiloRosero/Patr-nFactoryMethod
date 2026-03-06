import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// =====================================================================
// CONCRETE PRODUCTS — MEXICO
// Each class implements DocumentProcessor for a specific document type
// under Mexican regulations (SAT, CNBV, Ley de Firma Electronica).
// =====================================================================


// ----- Factura Electronica (CFDI) -----

class MexicoFacturaElectronica implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xml", ".docx"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para CFDI Mexico. "
                + "Formatos validos: .pdf  .xml  .docx",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "CFDI procesado bajo normas SAT Mexico - Version 4.0 Anexo 20. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Factura Electronica"; }
    @Override public String  getCountry()            { return "Mexico"; }
}


// ----- Contrato Legal -----

class MexicoContratoLegal implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".doc", ".docx", ".txt", ".md"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Contrato Legal en Mexico. "
                + "Formatos validos: .pdf  .doc  .docx  .txt  .md",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Contrato Legal validado bajo Codigo Civil Federal Mexico Art. 1793. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Contrato Legal"; }
    @Override public String  getCountry()            { return "Mexico"; }
}


// ----- Reporte Financiero -----

class MexicoReporteFinanciero implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xlsx", ".csv"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Reporte Financiero en Mexico. "
                + "Formatos validos: .pdf  .xlsx  .csv",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Reporte Financiero procesado bajo normas CNBV Mexico - NIF B-10. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Reporte Financiero"; }
    @Override public String  getCountry()            { return "Mexico"; }
}


// ----- Certificado Digital -----

class MexicoCertificadoDigital implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xml", ".txt"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Certificado Digital en Mexico. "
                + "Formatos validos: .pdf  .xml  .txt",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Certificado Digital emitido bajo Ley de Firma Electronica Avanzada Mexico (FIEL). "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Certificado Digital"; }
    @Override public String  getCountry()            { return "Mexico"; }
}


// ----- Declaracion Tributaria -----

class MexicoDeclaracionTributaria implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xml", ".csv", ".xlsx"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Declaracion Tributaria en Mexico. "
                + "Formatos validos: .pdf  .xml  .csv  .xlsx",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Declaracion Tributaria procesada bajo normas SAT Mexico - Declaracion Anual ISR. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Declaracion Tributaria"; }
    @Override public String  getCountry()            { return "Mexico"; }
}

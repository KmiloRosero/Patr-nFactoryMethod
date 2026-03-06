import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// =====================================================================
// CONCRETE PRODUCTS — ARGENTINA
// Each class implements DocumentProcessor for a specific document type
// under Argentine regulations (AFIP, CNV, Ley 25.506).
// =====================================================================


// ----- Factura Electronica -----

class ArgentinaFacturaElectronica implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xml", ".doc", ".docx", ".txt"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Factura Electronica en Argentina. "
                + "Formatos validos: .pdf  .xml  .doc  .docx  .txt",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Factura Electronica procesada bajo normas AFIP Argentina - RG 4291. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Factura Electronica"; }
    @Override public String  getCountry()            { return "Argentina"; }
}


// ----- Contrato Legal -----

class ArgentinaContratoLegal implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".doc", ".docx", ".txt", ".md"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Contrato Legal en Argentina. "
                + "Formatos validos: .pdf  .doc  .docx  .txt  .md",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Contrato Legal validado bajo Codigo Civil y Comercial Argentina - Art. 1 a 18. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Contrato Legal"; }
    @Override public String  getCountry()            { return "Argentina"; }
}


// ----- Reporte Financiero -----

class ArgentinaReporteFinanciero implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xlsx", ".csv", ".txt"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Reporte Financiero en Argentina. "
                + "Formatos validos: .pdf  .xlsx  .csv  .txt",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Reporte Financiero procesado bajo normas CNV Argentina - RT 26 (NIIF). "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Reporte Financiero"; }
    @Override public String  getCountry()            { return "Argentina"; }
}


// ----- Certificado Digital -----

class ArgentinaCertificadoDigital implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".md", ".txt", ".xml"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Certificado Digital en Argentina. "
                + "Formatos validos: .pdf  .md  .txt  .xml",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Certificado Digital emitido bajo Ley 25.506 de Firma Digital Argentina. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Certificado Digital"; }
    @Override public String  getCountry()            { return "Argentina"; }
}


// ----- Declaracion Tributaria -----

class ArgentinaDeclaracionTributaria implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xml", ".csv", ".xlsx", ".txt"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Declaracion Tributaria en Argentina. "
                + "Formatos validos: .pdf  .xml  .csv  .xlsx  .txt",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Declaracion Tributaria procesada bajo normas AFIP Argentina - Impuesto a las Ganancias. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Declaracion Tributaria"; }
    @Override public String  getCountry()            { return "Argentina"; }
}

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// =====================================================================
// CONCRETE PRODUCTS — COLOMBIA
// Each class implements DocumentProcessor for a specific document type
// under Colombian regulations (DIAN, Superfinanciera, Ley 527/1999).
// =====================================================================


// ----- Factura Electrónica -----

class ColombiaFacturaElectronica implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xml", ".doc", ".docx"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Factura Electronica en Colombia. "
                + "Formatos validos: .pdf  .xml  .doc  .docx",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Factura Electronica procesada bajo norma DIAN Colombia - Resolucion 000042. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Factura Electronica"; }
    @Override public String  getCountry()            { return "Colombia"; }
}


// ----- Contrato Legal -----

class ColombiaContratoLegal implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".doc", ".docx", ".txt"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Contrato Legal en Colombia. "
                + "Formatos validos: .pdf  .doc  .docx  .txt",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Contrato Legal validado bajo Codigo Civil Colombia Art. 1495. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Contrato Legal"; }
    @Override public String  getCountry()            { return "Colombia"; }
}


// ----- Reporte Financiero -----

class ColombiaReporteFinanciero implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xlsx", ".csv", ".txt"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Reporte Financiero en Colombia. "
                + "Formatos validos: .pdf  .xlsx  .csv  .txt",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Reporte Financiero procesado bajo normas NIIF Colombia - Superfinanciera. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Reporte Financiero"; }
    @Override public String  getCountry()            { return "Colombia"; }
}


// ----- Certificado Digital -----

class ColombiaCertificadoDigital implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".md", ".txt"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Certificado Digital en Colombia. "
                + "Formatos validos: .pdf  .md  .txt",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Certificado Digital emitido bajo Ley 527 de 1999 Colombia (Comercio Electronico). "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Certificado Digital"; }
    @Override public String  getCountry()            { return "Colombia"; }
}


// ----- Declaracion Tributaria -----

class ColombiaDeclaracionTributaria implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xml", ".csv", ".xlsx"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Declaracion Tributaria en Colombia. "
                + "Formatos validos: .pdf  .xml  .csv  .xlsx",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Declaracion Tributaria procesada bajo DIAN - Estatuto Tributario Colombia. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Declaracion Tributaria"; }
    @Override public String  getCountry()            { return "Colombia"; }
}

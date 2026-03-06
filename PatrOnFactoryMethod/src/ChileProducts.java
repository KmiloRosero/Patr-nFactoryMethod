import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// =====================================================================
// CONCRETE PRODUCTS — CHILE
// Each class implements DocumentProcessor for a specific document type
// under Chilean regulations (SII, CMF, Ley 19.799).
// =====================================================================


// ----- Factura Electronica (DTE) -----

class ChileFacturaElectronica implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xml", ".docx"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para DTE Chile. "
                + "Formatos validos: .pdf  .xml  .docx",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "DTE procesado bajo normas SII Chile - Resolucion 45 Exenta. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Factura Electronica"; }
    @Override public String  getCountry()            { return "Chile"; }
}


// ----- Contrato Legal -----

class ChileContratoLegal implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".doc", ".docx", ".txt"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Contrato Legal en Chile. "
                + "Formatos validos: .pdf  .doc  .docx  .txt",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Contrato Legal validado bajo Codigo Civil Chile Art. 1438 (obligaciones). "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Contrato Legal"; }
    @Override public String  getCountry()            { return "Chile"; }
}


// ----- Reporte Financiero -----

class ChileReporteFinanciero implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xlsx", ".csv", ".txt", ".md"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Reporte Financiero en Chile. "
                + "Formatos validos: .pdf  .xlsx  .csv  .txt  .md",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Reporte Financiero procesado bajo normas CMF Chile - IFRS full adoption. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Reporte Financiero"; }
    @Override public String  getCountry()            { return "Chile"; }
}


// ----- Certificado Digital -----

class ChileCertificadoDigital implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xml", ".txt", ".md"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Certificado Digital en Chile. "
                + "Formatos validos: .pdf  .xml  .txt  .md",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Certificado Digital emitido bajo Ley 19.799 Documentos Electronicos Chile. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Certificado Digital"; }
    @Override public String  getCountry()            { return "Chile"; }
}


// ----- Declaracion Tributaria -----

class ChileDeclaracionTributaria implements DocumentProcessor {

    private static final Set<String> VALID_FORMATS =
            new HashSet<>(Arrays.asList(".pdf", ".xml", ".csv", ".xlsx"));

    @Override
    public ProcessingResult process(String fileName, String format) {
        if (!validate(format)) {
            return new ProcessingResult(false,
                "Formato " + format + " no permitido para Declaracion Tributaria en Chile. "
                + "Formatos validos: .pdf  .xml  .csv  .xlsx",
                getCountry(), getDocumentType(), format, fileName);
        }
        return new ProcessingResult(true,
            "Declaracion Tributaria procesada bajo normas SII Chile - Formulario 22 Renta. "
            + "Archivo: " + fileName,
            getCountry(), getDocumentType(), format, fileName);
    }

    @Override public boolean validate(String format) { return VALID_FORMATS.contains(format.toLowerCase()); }
    @Override public String  getDocumentType()       { return "Declaracion Tributaria"; }
    @Override public String  getCountry()            { return "Chile"; }
}

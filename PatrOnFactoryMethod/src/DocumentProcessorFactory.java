// =====================================================================
// CREATOR — ABSTRACT FACTORY CLASS
// Declares the factory method createProcessor() that subclasses must
// implement. Also provides processDocument() as a template that calls
// createProcessor() internally, handling null and runtime errors.
// =====================================================================

public abstract class DocumentProcessorFactory {


    public abstract DocumentProcessor createProcessor(String documentType);


    public abstract String getCountryName();


    public ProcessingResult processDocument(String documentType,
                                            String fileName,
                                            String format) {
        try {
            DocumentProcessor processor = createProcessor(documentType);

            if (processor == null) {
                return new ProcessingResult(false,
                    "Tipo '" + documentType + "' no soportado en " + getCountryName()
                    + ". Tipos validos: Factura Electronica, Contrato Legal, "
                    + "Reporte Financiero, Certificado Digital, Declaracion Tributaria.",
                    getCountryName(), documentType, format, fileName);
            }

            return processor.process(fileName, format);

        } catch (Exception e) {
            return new ProcessingResult(false,
                "Error critico al procesar documento: " + e.getMessage(),
                getCountryName(), documentType, format, fileName);
        }
    }
}


class ColombiaFactory extends DocumentProcessorFactory {

    @Override
    public DocumentProcessor createProcessor(String documentType) {
        switch (documentType) {
            case "Factura Electronica":   return new ColombiaFacturaElectronica();
            case "Contrato Legal":        return new ColombiaContratoLegal();
            case "Reporte Financiero":    return new ColombiaReporteFinanciero();
            case "Certificado Digital":   return new ColombiaCertificadoDigital();
            case "Declaracion Tributaria":return new ColombiaDeclaracionTributaria();
            default:                      return null;
        }
    }

    @Override
    public String getCountryName() { return "Colombia"; }
}



class MexicoFactory extends DocumentProcessorFactory {

    @Override
    public DocumentProcessor createProcessor(String documentType) {
        switch (documentType) {
            case "Factura Electronica":   return new MexicoFacturaElectronica();
            case "Contrato Legal":        return new MexicoContratoLegal();
            case "Reporte Financiero":    return new MexicoReporteFinanciero();
            case "Certificado Digital":   return new MexicoCertificadoDigital();
            case "Declaracion Tributaria":return new MexicoDeclaracionTributaria();
            default:                      return null;
        }
    }

    @Override
    public String getCountryName() { return "Mexico"; }
}


class ArgentinaFactory extends DocumentProcessorFactory {

    @Override
    public DocumentProcessor createProcessor(String documentType) {
        switch (documentType) {
            case "Factura Electronica":   return new ArgentinaFacturaElectronica();
            case "Contrato Legal":        return new ArgentinaContratoLegal();
            case "Reporte Financiero":    return new ArgentinaReporteFinanciero();
            case "Certificado Digital":   return new ArgentinaCertificadoDigital();
            case "Declaracion Tributaria":return new ArgentinaDeclaracionTributaria();
            default:                      return null;
        }
    }

    @Override
    public String getCountryName() { return "Argentina"; }
}

class ChileFactory extends DocumentProcessorFactory {

    @Override
    public DocumentProcessor createProcessor(String documentType) {
        switch (documentType) {
            case "Factura Electronica":   return new ChileFacturaElectronica();
            case "Contrato Legal":        return new ChileContratoLegal();
            case "Reporte Financiero":    return new ChileReporteFinanciero();
            case "Certificado Digital":   return new ChileCertificadoDigital();
            case "Declaracion Tributaria":return new ChileDeclaracionTributaria();
            default:                      return null;
        }
    }

    @Override
    public String getCountryName() { return "Chile"; }
}

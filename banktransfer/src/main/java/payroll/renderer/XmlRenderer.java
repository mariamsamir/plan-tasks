package payroll.renderer;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.Optional;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import payroll.domain.PaymentInstruction;
import payroll.exception.XMLRenderException;

public class XmlRenderer {

    public static Optional<String> render(PaymentInstruction instruction) throws XMLRenderException {
        try {
            JAXBContext context = JAXBContext.newInstance(PaymentInstruction.class);
            Marshaller mar = context.createMarshaller();
            mar.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            OutputStream os = new ByteArrayOutputStream();
            mar.marshal(instruction, os);
            return Optional.of(os.toString());
        } catch (Exception e) {
            System.out.println("Error rendering XML: " + e.getMessage());
            throw new XMLRenderException("Error rendering XML", e);
        }

    }
}

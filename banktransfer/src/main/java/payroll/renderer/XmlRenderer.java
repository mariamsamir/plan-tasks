package payroll.renderer;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.Optional;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import payroll.domain.PaymentInstruction;

public class XmlRenderer {

    public static Optional<String> render(PaymentInstruction instruction) {
        try {
            JAXBContext context = JAXBContext.newInstance(PaymentInstruction.class);
            Marshaller mar = context.createMarshaller();
            mar.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            OutputStream os = new ByteArrayOutputStream();
            mar.marshal(instruction, os);
            return Optional.of(os.toString());
        } catch (Exception e) {
            System.out.println("Error rendering XML: " + e.getMessage());
            return Optional.empty();
        }

    }
}

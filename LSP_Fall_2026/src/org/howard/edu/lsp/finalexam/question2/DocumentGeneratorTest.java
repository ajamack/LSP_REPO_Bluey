package org.howard.edu.lsp.finalexam.question2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** JUnit 5 tests for the document generators and shared registry. */
public class DocumentGeneratorTest {

    /** Verifies generating PDF produces the expected message. */
    @Test void testPDFGeneration() {
        DocumentGenerator generator = new PdfGenerator();
        String result = generator.generate();
        assertEquals("Generating PDF document", result);
    }

    /** Verifies generating Word produces the expected message. */
    @Test void testWordGeneration() {
        DocumentGenerator generator = new WordGenerator();
        String result = generator.generate();
        assertEquals("Generating Word document", result);
    }

    /** Verifies generating Text produces the expected message. */
    @Test void testTextGeneration() {
        DocumentGenerator generator = new TextGenerator();
        String result = generator.generate();
        assertEquals("Generating Text document", result);
    }

    /** Verifies repeated requests for the registry return the same object. */
    @Test void testSharedRegistryIdentity() {
        DocumentRegistry registry1 = DocumentRegistry.getInstance();
        DocumentRegistry registry2 = DocumentRegistry.getInstance();
        assertNotNull(registry1);
        assertSame(registry1, registry2);
    }

    /** Verifies three documents through different generators increment
     * the shared count by exactly three. Do not assume initial count zero. */
    @Test void testApplicationWideDocumentCount() {
        DocumentGenerator pdf = new PdfGenerator();
        DocumentGenerator word = new WordGenerator();
        DocumentGenerator text = new TextGenerator();

        int initialCount = DocumentRegistry.getInstance().getDocumentCount();
        pdf.generate();
        word.generate();
        text.generate();
        int finalCount = DocumentRegistry.getInstance().getDocumentCount();

        assertEquals(3, finalCount - initialCount);
        assertEquals(pdf.getDocumentCount(), word.getDocumentCount());
    }
}
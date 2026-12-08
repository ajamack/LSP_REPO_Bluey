package org.howard.edu.lsp.finalexam.question2;

/** Concrete creator for Word documents. */
public class WordGenerator extends DocumentGenerator {
    /**
     * Creates a Word document.
     * @return a new WordDocument
     */
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}
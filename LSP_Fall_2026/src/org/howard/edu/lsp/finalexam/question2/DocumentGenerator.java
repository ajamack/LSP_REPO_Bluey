package org.howard.edu.lsp.finalexam.question2;

/** Abstract creator in the Factory Method pattern. */
public abstract class DocumentGenerator {

    /**
     * Factory method that subclasses implement to create a document.
     * @return a new Document
     */
    protected abstract Document createDocument();

    /**
     * Creates and generates a document, then records it in the shared registry.
     * @return the generation message
     */
    public String generate() {
        Document document = createDocument();
        String result = document.generate();
        DocumentRegistry.getInstance().recordDocument();
        return result;
    }

    /**
     * Returns the application-wide document count.
     * @return the shared document count
     */
    public int getDocumentCount() {
        return DocumentRegistry.getInstance().getDocumentCount();
    }
}
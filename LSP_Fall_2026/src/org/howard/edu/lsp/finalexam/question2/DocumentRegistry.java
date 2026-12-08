package org.howard.edu.lsp.finalexam.question2;

/** Singleton registry that tracks the application-wide document count. */
public class DocumentRegistry {
    private static final DocumentRegistry INSTANCE = new DocumentRegistry();
    private int documentCount = 0;

    /** Private constructor prevents outside creation. */
    private DocumentRegistry() { }

    /**
     * Returns the single registry instance.
     * @return the shared DocumentRegistry
     */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /** Records one generated document. */
    public synchronized void recordDocument() {
        documentCount++;
    }

    /**
     * Returns the total number of generated documents.
     * @return the document count
     */
    public synchronized int getDocumentCount() {
        return documentCount;
    }
}
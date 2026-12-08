Design Explanation and Justification (5 Points)

I chose the Factory Method. 
- DocumentGenerator is abstract with the factory method createDocument().
PdfGenerator, WordGenerator, TextGenerator override it to create PdfDocument, WordDocument, TextDocument.
- Singleton: DocumentRegistry has a private constructor and a static getInstance() and only one registry can exist.

Justification
- No if/else: each type has its own generator class.
- Creating documents is separate from using them.
- One shared registry fixes the wrong counts from the original.
- The count only increases after a successful generate().
How They Work Together: Every generator's generate() calls DocumentRegistry.getInstance().recordDocument(), so all generators update the same count.

Requirements Evolution (5 Points)
Add:
- HtmlDocument and CsvDocument (implement Document)
- HtmlGenerator and CsvGenerator (extend DocumentGenerator, override createDocument())

No existing classes change. The new generators inherit generate(), so they share the same registry.
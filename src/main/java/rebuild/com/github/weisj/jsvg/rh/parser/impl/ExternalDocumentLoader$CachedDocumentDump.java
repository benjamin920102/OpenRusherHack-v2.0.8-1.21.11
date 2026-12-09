package rebuild.com.github.weisj.jsvg.rh.parser.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument.class
public final class ExternalDocumentLoader$CachedDocumentDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument", null, "java/lang/Object", null);

classWriter.visitSource("ExternalDocumentLoader.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument", "com/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader", "CachedDocument", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "document", "Lcom/github/weisj/jsvg/rh/parser/impl/ParsedDocument;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(92, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC | ACC_SYNTHETIC, "access$000", "(Lcom/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument;)Lcom/github/weisj/jsvg/rh/parser/impl/ParsedDocument;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(92, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument", "document", "Lcom/github/weisj/jsvg/rh/parser/impl/ParsedDocument;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x0", "Lcom/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_SYNTHETIC, "<init>", "(Lcom/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$1;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(92, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x0", "Lcom/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$1;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC | ACC_SYNTHETIC, "access$002", "(Lcom/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument;Lcom/github/weisj/jsvg/rh/parser/impl/ParsedDocument;)Lcom/github/weisj/jsvg/rh/parser/impl/ParsedDocument;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(92, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(DUP_X1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument", "document", "Lcom/github/weisj/jsvg/rh/parser/impl/ParsedDocument;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x0", "Lcom/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader$CachedDocument;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x1", "Lcom/github/weisj/jsvg/rh/parser/impl/ParsedDocument;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}

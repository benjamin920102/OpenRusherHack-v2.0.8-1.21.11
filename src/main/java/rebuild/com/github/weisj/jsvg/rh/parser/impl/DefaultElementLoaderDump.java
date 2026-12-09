package rebuild.com.github.weisj.jsvg.rh.parser.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader.class
public final class DefaultElementLoaderDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader", null, "java/lang/Object", new String[] { "com/github/weisj/jsvg/rh/parser/ElementLoader" });

classWriter.visitSource("DefaultElementLoader.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader", "AllowExternalResources", ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DocumentLoader", "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader", "DocumentLoader", ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/parser/impl/Url$RequireFragment", "com/github/weisj/jsvg/rh/parser/impl/Url", "RequireFragment", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DefaultDocumentLoader", "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader", "DefaultDocumentLoader", ACC_PRIVATE | ACC_STATIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "DEFAULT_DOCUMENT_LOADER", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DocumentLoader;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "documentLoader", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DocumentLoader;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(42, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader", "createDocumentLoader", "(Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;)Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DocumentLoader;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader", "documentLoader", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DocumentLoader;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(43, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("allowExternalResources", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "createDocumentLoader", "(Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;)Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DocumentLoader;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "DENY", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader", "DEFAULT_DOCUMENT_LOADER", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DocumentLoader;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(47, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/parser/impl/ExternalDocumentLoader", "<init>", "()V", false);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("allowExternalResources", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "loadElement", "(Ljava/lang/Class;Ljava/lang/String;Lcom/github/weisj/jsvg/rh/parser/DomDocument;)Ljava/lang/Object;", "<T:Ljava/lang/Object;>(Ljava/lang/Class<TT;>;Ljava/lang/String;Lcom/github/weisj/jsvg/rh/parser/DomDocument;)TT;", null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/impl/Url$RequireFragment", "YES", "Lcom/github/weisj/jsvg/rh/parser/impl/Url$RequireFragment;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/parser/impl/Url", "parse", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/parser/impl/Url$RequireFragment;)Lcom/github/weisj/jsvg/rh/parser/impl/Url;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(53, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(54, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/parser/impl/Url"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(55, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/Url", "url", "()Ljava/lang/String;", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(56, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader", "documentLoader", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DocumentLoader;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/Url", "url", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DocumentLoader", "resolveDocument", "(Lcom/github/weisj/jsvg/rh/parser/DomDocument;Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/parser/DomDocument;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(57, label6);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitJumpInsn(IFNONNULL, label4);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(59, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/parser/DomDocument"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/Url", "fragment", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/parser/DomDocument", "getElementById", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("type", "Ljava/lang/Class;", "Ljava/lang/Class<TT;>;", label0, label7, 1);
methodVisitor.visitLocalVariable("value", "Ljava/lang/String;", null, label0, label7, 2);
methodVisitor.visitLocalVariable("document", "Lcom/github/weisj/jsvg/rh/parser/DomDocument;", null, label0, label7, 3);
methodVisitor.visitLocalVariable("url", "Lcom/github/weisj/jsvg/rh/parser/impl/Url;", null, label1, label7, 4);
methodVisitor.visitLocalVariable("resolutionDocument", "Lcom/github/weisj/jsvg/rh/parser/DomDocument;", null, label3, label7, 5);
methodVisitor.visitMaxs(3, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DefaultDocumentLoader");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DefaultDocumentLoader", "<init>", "(Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$1;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader", "DEFAULT_DOCUMENT_LOADER", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$DocumentLoader;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}

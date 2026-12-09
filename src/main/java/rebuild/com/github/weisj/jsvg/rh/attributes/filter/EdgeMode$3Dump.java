package rebuild.com.github.weisj.jsvg.rh.attributes.filter;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/filter/EdgeMode$3.class
public final class EdgeMode$3Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/github/weisj/jsvg/rh/attributes/filter/EdgeMode$3", null, "com/github/weisj/jsvg/rh/attributes/filter/EdgeMode", null);

classWriter.visitSource("EdgeMode.java", null);

classWriter.visitOuterClass("com/github/weisj/jsvg/rh/attributes/filter/EdgeMode", null, null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/filter/EdgeMode$1", null, null, ACC_FINAL | ACC_ENUM);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/util/ImageUtil$Premultiplied", "com/github/weisj/jsvg/rh/util/ImageUtil", "Premultiplied", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/filter/EdgeMode$ConvolveOperation", "com/github/weisj/jsvg/rh/attributes/filter/EdgeMode", "ConvolveOperation", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/filter/EdgeMode$3", null, null, ACC_FINAL | ACC_ENUM);

{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Ljava/lang/String;I)V", null, null);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/EdgeMode", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/filter/EdgeMode$1;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/EdgeMode$3;", null, label0, label1, 0);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "convolve", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;Ljava/awt/image/ImageProducer;Lcom/github/weisj/jsvg/rh/attributes/filter/EdgeMode$ConvolveOperation;)Ljava/awt/image/ImageProducer;", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "renderingHints", "()Ljava/awt/RenderingHints;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/util/ImageUtil$Premultiplied", "Yes", "Lcom/github/weisj/jsvg/rh/util/ImageUtil$Premultiplied;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(55, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ImageUtil", "copy", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/image/ImageProducer;Lcom/github/weisj/jsvg/rh/util/ImageUtil$Premultiplied;)Ljava/awt/image/BufferedImage;", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_0);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(54, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/EdgeMode", "access$300", "(Ljava/awt/RenderingHints;Ljava/awt/image/BufferedImage;Lcom/github/weisj/jsvg/rh/attributes/filter/EdgeMode$ConvolveOperation;I)Ljava/awt/image/ImageProducer;", false);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/EdgeMode$3;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("filterContext", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("producer", "Ljava/awt/image/ImageProducer;", null, label0, label3, 3);
methodVisitor.visitLocalVariable("convolveOperation", "Lcom/github/weisj/jsvg/rh/attributes/filter/EdgeMode$ConvolveOperation;", null, label0, label3, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}

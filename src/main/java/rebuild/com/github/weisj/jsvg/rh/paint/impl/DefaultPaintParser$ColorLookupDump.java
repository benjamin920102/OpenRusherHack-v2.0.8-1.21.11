package rebuild.com.github.weisj.jsvg.rh.paint.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser$ColorLookup.class
public final class DefaultPaintParser$ColorLookupDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser$ColorLookup", null, "java/lang/Object", null);

classWriter.visitSource("DefaultPaintParser.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser$ColorLookup", "com/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser", "ColorLookup", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser$ColorLookup$Cache", "com/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser$ColorLookup", "Cache", ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(152, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser$ColorLookup;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "colorMap", "()Ljava/util/Map;", "()Ljava/util/Map<Ljava/lang/String;Ljava/awt/Color;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(316, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser$ColorLookup$Cache", "INSTANCE", "Lcom/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser$ColorLookup$Cache;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser$ColorLookup$Cache", "access$100", "(Lcom/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser$ColorLookup$Cache;)Ljava/util/Map;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC | ACC_SYNTHETIC, "access$000", "()Ljava/util/Map;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(152, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/paint/impl/DefaultPaintParser$ColorLookup", "colorMap", "()Ljava/util/Map;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}

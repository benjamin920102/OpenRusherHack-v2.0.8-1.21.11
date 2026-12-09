package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/FileDescriptorCast$2$5.class
public final class FileDescriptorCast$2$5Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER, "org/newsclub/net/unix/FileDescriptorCast$2$5", "Ljava/lang/Object;Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider<Ljava/io/FileInputStream;>;", "java/lang/Object", new String[] { "org/newsclub/net/unix/FileDescriptorCast$CastingProvider" });

classWriter.visitSource("FileDescriptorCast.java", null);

classWriter.visitOuterClass("org/newsclub/net/unix/FileDescriptorCast$2", "addProviders", "()V");

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$2", null, null, 0);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$2$5", null, null, 0);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$CastingProvider", "org/newsclub/net/unix/FileDescriptorCast", "CastingProvider", ACC_PRIVATE | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$0", "Lorg/newsclub/net/unix/FileDescriptorCast$2;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Lorg/newsclub/net/unix/FileDescriptorCast$2;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(128, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "org/newsclub/net/unix/FileDescriptorCast$2$5", "this$0", "Lorg/newsclub/net/unix/FileDescriptorCast$2;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/FileDescriptorCast$2$5;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("this$0", "Lorg/newsclub/net/unix/FileDescriptorCast$2;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "provideAs", "(Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Ljava/io/FileInputStream;", "(Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class<-Ljava/io/FileInputStream;>;)Ljava/io/FileInputStream;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(132, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/FileDescriptorCast", "access$000", "()Ljava/util/function/Function;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast", "getFileDescriptor", "()Ljava/io/FileDescriptor;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Function", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/io/FileInputStream");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/FileDescriptorCast$2$5;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("fdc", "Lorg/newsclub/net/unix/FileDescriptorCast;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("desiredType", "Ljava/lang/Class;", "Ljava/lang/Class<-Ljava/io/FileInputStream;>;", label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "provideAs", "(Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Ljava/lang/Object;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(128, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$2$5", "provideAs", "(Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Ljava/io/FileInputStream;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/FileDescriptorCast$2$5;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}

package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/FileDescriptorCast$2.class
public final class FileDescriptorCast$2Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER, "org/newsclub/net/unix/FileDescriptorCast$2", null, "org/newsclub/net/unix/FileDescriptorCast$CastingProviderMap", null);

classWriter.visitSource("FileDescriptorCast.java", null);

classWriter.visitOuterClass("org/newsclub/net/unix/FileDescriptorCast", null, null);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$CastingProviderMap", "org/newsclub/net/unix/FileDescriptorCast", "CastingProviderMap", ACC_PRIVATE | ACC_STATIC | ACC_ABSTRACT);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$2", null, null, 0);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$2$1", null, null, 0);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$CastingProvider", "org/newsclub/net/unix/FileDescriptorCast", "CastingProvider", ACC_PRIVATE | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$2$2", null, null, 0);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$2$3", null, null, 0);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$2$4", null, null, 0);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$2$5", null, null, 0);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$2$6", null, null, 0);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$2$7", null, null, 0);

classWriter.visitInnerClass("java/lang/ProcessBuilder$Redirect", "java/lang/ProcessBuilder", "Redirect", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$2$8", null, null, 0);

{
methodVisitor = classWriter.visitMethod(0, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(94, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/FileDescriptorCast$CastingProviderMap", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/FileDescriptorCast$2;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "addProviders", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(97, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ljava/nio/channels/WritableByteChannel;"));
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/FileDescriptorCast$2$1");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/FileDescriptorCast$2$1", "<init>", "(Lorg/newsclub/net/unix/FileDescriptorCast$2;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$2", "addProvider", "(Ljava/lang/Class;Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(105, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ljava/nio/channels/ReadableByteChannel;"));
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/FileDescriptorCast$2$2");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/FileDescriptorCast$2$2", "<init>", "(Lorg/newsclub/net/unix/FileDescriptorCast$2;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$2", "addProvider", "(Ljava/lang/Class;Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(113, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ljava/nio/channels/FileChannel;"));
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/FileDescriptorCast$2$3");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/FileDescriptorCast$2$3", "<init>", "(Lorg/newsclub/net/unix/FileDescriptorCast$2;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$2", "addProvider", "(Ljava/lang/Class;Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(121, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ljava/io/FileOutputStream;"));
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/FileDescriptorCast$2$4");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/FileDescriptorCast$2$4", "<init>", "(Lorg/newsclub/net/unix/FileDescriptorCast$2;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$2", "addProvider", "(Ljava/lang/Class;Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(128, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ljava/io/FileInputStream;"));
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/FileDescriptorCast$2$5");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/FileDescriptorCast$2$5", "<init>", "(Lorg/newsclub/net/unix/FileDescriptorCast$2;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$2", "addProvider", "(Ljava/lang/Class;Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(135, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ljava/io/FileDescriptor;"));
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/FileDescriptorCast$2$6");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/FileDescriptorCast$2$6", "<init>", "(Lorg/newsclub/net/unix/FileDescriptorCast$2;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$2", "addProvider", "(Ljava/lang/Class;Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(142, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ljava/lang/Integer;"));
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/FileDescriptorCast$2$7");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/FileDescriptorCast$2$7", "<init>", "(Lorg/newsclub/net/unix/FileDescriptorCast$2;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$2", "addProvider", "(Ljava/lang/Class;Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(155, label7);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_FD_AS_REDIRECT", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFSocket", "supports", "(Lorg/newsclub/net/unix/AFSocketCapability;)Z", false);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label8);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(156, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ljava/lang/ProcessBuilder$Redirect;"));
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/FileDescriptorCast$2$8");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/FileDescriptorCast$2$8", "<init>", "(Lorg/newsclub/net/unix/FileDescriptorCast$2;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$2", "addProvider", "(Ljava/lang/Class;Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;)V", false);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(169, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/FileDescriptorCast$2;", null, label0, label10, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}

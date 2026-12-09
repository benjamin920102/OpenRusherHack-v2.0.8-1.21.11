package rebuild.com.github.weisj.jsvg.rh.logging.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper.class
public final class LogManagerImpl$JavaUtilLoggerWrapperDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper", null, "java/lang/Object", new String[] { "com/github/weisj/jsvg/rh/logging/Logger" });

classWriter.visitSource("LogManagerImpl.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper", "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl", "JavaUtilLoggerWrapper", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$WrapperLogRecord", "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl", "WrapperLogRecord", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/logging/Logger$Level", "com/github/weisj/jsvg/rh/logging/Logger", "Level", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "logger", "Ljava/util/logging/Logger;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/util/logging/Logger;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(68, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper", "logger", "Ljava/util/logging/Logger;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(69, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("logger", "Ljava/util/logging/Logger;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "log", "(Lcom/github/weisj/jsvg/rh/logging/Logger$Level;Ljava/lang/String;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(73, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper", "logger", "Ljava/util/logging/Logger;");
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$WrapperLogRecord");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper", "toJavaUtilLevel", "(Lcom/github/weisj/jsvg/rh/logging/Logger$Level;)Ljava/util/logging/Level;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$WrapperLogRecord", "<init>", "(Ljava/util/logging/Level;Ljava/lang/String;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/logging/Logger", "log", "(Ljava/util/logging/LogRecord;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(74, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("level", "Lcom/github/weisj/jsvg/rh/logging/Logger$Level;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("message", "Ljava/lang/String;", null, label0, label2, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "log", "(Lcom/github/weisj/jsvg/rh/logging/Logger$Level;Ljava/lang/String;Ljava/lang/Throwable;)V", null, null);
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
methodVisitor.visitLineNumber(78, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$WrapperLogRecord");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper", "toJavaUtilLevel", "(Lcom/github/weisj/jsvg/rh/logging/Logger$Level;)Ljava/util/logging/Level;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$WrapperLogRecord", "<init>", "(Ljava/util/logging/Level;Ljava/lang/String;)V", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(79, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$WrapperLogRecord", "setThrown", "(Ljava/lang/Throwable;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(80, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper", "logger", "Ljava/util/logging/Logger;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/logging/Logger", "log", "(Ljava/util/logging/LogRecord;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(81, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("level", "Lcom/github/weisj/jsvg/rh/logging/Logger$Level;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("message", "Ljava/lang/String;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("e", "Ljava/lang/Throwable;", null, label0, label4, 3);
methodVisitor.visitLocalVariable("logRecord", "Lcom/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$WrapperLogRecord;", null, label1, label4, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "log", "(Lcom/github/weisj/jsvg/rh/logging/Logger$Level;Ljava/util/function/Supplier;)V", "(Lcom/github/weisj/jsvg/rh/logging/Logger$Level;Ljava/util/function/Supplier<Ljava/lang/String;>;)V", null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, TypePath.fromString("0;"), "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(85, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper", "toJavaUtilLevel", "(Lcom/github/weisj/jsvg/rh/logging/Logger$Level;)Ljava/util/logging/Level;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(86, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper", "logger", "Ljava/util/logging/Logger;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/logging/Logger", "isLoggable", "(Ljava/util/logging/Level;)Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(87, label3);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(89, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/logging/Level"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper", "logger", "Ljava/util/logging/Logger;");
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$WrapperLogRecord");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Supplier", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/String");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$WrapperLogRecord", "<init>", "(Ljava/util/logging/Level;Ljava/lang/String;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/logging/Logger", "log", "(Ljava/util/logging/LogRecord;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(90, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("level", "Lcom/github/weisj/jsvg/rh/logging/Logger$Level;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("messageSupplier", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<Ljava/lang/String;>;", label0, label5, 2);
methodVisitor.visitLocalVariable("javaUtilLevel", "Ljava/util/logging/Level;", null, label1, label5, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "toJavaUtilLevel", "(Lcom/github/weisj/jsvg/rh/logging/Logger$Level;)Ljava/util/logging/Level;", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(93, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1", "$SwitchMap$com$github$weisj$jsvg$logging$Logger$Level", "[I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/logging/Logger$Level", "ordinal", "()I", false);
methodVisitor.visitInsn(IALOAD);
Label label1 = new Label();
Label label2 = new Label();
Label label3 = new Label();
Label label4 = new Label();
Label label5 = new Label();
methodVisitor.visitTableSwitchInsn(1, 4, label5, new Label[] { label1, label2, label3, label4 });
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(95, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "java/util/logging/Level", "FINE", "Ljava/util/logging/Level;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(97, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "java/util/logging/Level", "INFO", "Ljava/util/logging/Level;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(99, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "java/util/logging/Level", "WARNING", "Ljava/util/logging/Level;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(101, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "java/util/logging/Level", "SEVERE", "Ljava/util/logging/Level;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(103, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/lang/IllegalArgumentException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("Unknown log level: ");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/IllegalArgumentException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("level", "Lcom/github/weisj/jsvg/rh/logging/Logger$Level;", null, label0, label6, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_SYNTHETIC, "<init>", "(Ljava/util/logging/Logger;Lcom/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(64, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper", "<init>", "(Ljava/util/logging/Logger;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$JavaUtilLoggerWrapper;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x0", "Ljava/util/logging/Logger;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("x1", "Lcom/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}

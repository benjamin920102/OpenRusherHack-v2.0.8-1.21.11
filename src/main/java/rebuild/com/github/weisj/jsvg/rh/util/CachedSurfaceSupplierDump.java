package rebuild.com.github.weisj.jsvg.rh.util;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier.class
public final class CachedSurfaceSupplierDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
return classWriter.toByteArray();
}
private static final class Part0 implements Opcodes {
final ClassWriter classWriter;
Part0(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
classWriter.visit(V1_8, ACC_PUBLIC | ACC_SUPER, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", null, "java/lang/Object", null);
classWriter.visitSource("CachedSurfaceSupplier.java", null);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier", "com/github/weisj/jsvg/rh/util/BlittableImage", "BufferSurfaceSupplier", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);
classWriter.visitInnerClass("java/awt/RenderingHints$Key", "java/awt/RenderingHints", "Key", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache", "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "Cache", ACC_PRIVATE | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage", "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "CachedImage", ACC_PRIVATE | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner", "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "ResourceCleaner", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$1", null, null, ACC_STATIC | ACC_SYNTHETIC);
classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "surfaceSupplier", "Lcom/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "cache", "Ljava/lang/ThreadLocal;", "Ljava/lang/ThreadLocal<Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache;>;", null);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lcom/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "lambda$new$0", "()Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache;", false), Type.getType("()Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/ThreadLocal", "withInitial", "(Ljava/util/function/Supplier;)Ljava/lang/ThreadLocal;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "cache", "Ljava/lang/ThreadLocal;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(44, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "surfaceSupplier", "Lcom/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(45, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("surfaceSupplier", "Lcom/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier;", null, label0, label4, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "useCache", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Z", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(48, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "platformSupport", "()Lcom/github/weisj/jsvg/rh/renderer/PlatformSupport;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/PlatformSupport", "isLongLived", "()Z", true);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/renderer/SVGRenderingHints", "KEY_CACHE_OFFSCREEN_IMAGE", "Ljava/awt/RenderingHints$Key;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(49, label2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "renderingHint", "(Ljava/awt/RenderingHints$Key;)Ljava/lang/Object;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/renderer/SVGRenderingHints", "VALUE_NO_CACHE", "Ljava/lang/Object;");
methodVisitor.visitJumpInsn(IF_ACMPEQ, label1);
methodVisitor.visitInsn(ICONST_1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(48, label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("renderContext", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "surfaceSupplier", "(Z)Lcom/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier;", null, null);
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
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitVarInsn(ILOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(56, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "surfaceSupplier", "Lcom/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(58, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("createBufferSurface", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier;)Lcom/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/awt/geom/AffineTransform;DD)Ljava/awt/image/BufferedImage;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "createBufferSurface", "(Ljava/awt/geom/AffineTransform;DD)Ljava/awt/image/BufferedImage;", false), Type.getType("(Ljava/awt/geom/AffineTransform;DD)Ljava/awt/image/BufferedImage;")});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("useCache", "Z", null, label0, label3, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
}
}
private static final class Part1 implements Opcodes {
final ClassWriter classWriter;
Part1(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "createBufferSurface", "(Ljava/awt/geom/AffineTransform;DD)Ljava/awt/image/BufferedImage;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(63, label2);
methodVisitor.visitTypeInsn(NEW, "java/lang/UnsupportedOperationException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CachedSurfaceSupplier does not support transformations");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/UnsupportedOperationException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(65, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "cache", "Ljava/lang/ThreadLocal;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/ThreadLocal", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache");
methodVisitor.visitVarInsn(ASTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(66, label3);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache", "access$000", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache;)Ljava/util/List;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(67, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache", "java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(68, label6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(69, label7);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage", "access$100", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;)Ljava/lang/ref/SoftReference;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/ref/SoftReference", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/awt/image/BufferedImage");
methodVisitor.visitVarInsn(ASTORE, 9);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(70, label8);
methodVisitor.visitVarInsn(ALOAD, 9);
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label9);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(71, label10);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "remove", "()V", true);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(72, label11);
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(74, label9);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage", "java/awt/image/BufferedImage"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage", "access$200", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;)Z", false);
Label label12 = new Label();
methodVisitor.visitJumpInsn(IFNE, label12);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/BufferedImage", "getWidth", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitVarInsn(DLOAD, 2);
methodVisitor.visitInsn(DCMPL);
methodVisitor.visitJumpInsn(IFLT, label12);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/BufferedImage", "getHeight", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitInsn(DCMPL);
methodVisitor.visitJumpInsn(IFLT, label12);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(75, label13);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage", "access$202", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;Z)Z", false);
methodVisitor.visitInsn(POP);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(76, label14);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("run", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;)Ljava/lang/Runnable;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()V"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "lambda$createBufferSurface$1", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;)V", false), Type.getType("()V")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner", "<init>", "(Ljava/lang/Object;Ljava/lang/Runnable;)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache", "access$302", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache;Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner;)Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner;", false);
methodVisitor.visitInsn(POP);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(77, label15);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(DLOAD, 2);
methodVisitor.visitInsn(D2I);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitInsn(D2I);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/BufferedImage", "getSubimage", "(IIII)Ljava/awt/image/BufferedImage;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(79, label12);
methodVisitor.visitFrame(Opcodes.F_CHOP,2, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(80, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "surfaceSupplier", "Lcom/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier;");
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(DLOAD, 2);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier", "createBufferSurface", "(Ljava/awt/geom/AffineTransform;DD)Ljava/awt/image/BufferedImage;", true);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(81, label16);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage", "<init>", "(Ljava/awt/image/BufferedImage;Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$1;)V", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(82, label17);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache", "access$000", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache;)Ljava/util/List;", false);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(83, label18);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("run", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;)Ljava/lang/Runnable;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()V"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "lambda$createBufferSurface$2", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;)V", false), Type.getType("()V")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner", "<init>", "(Ljava/lang/Object;Ljava/lang/Runnable;)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache", "access$302", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache;Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner;)Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner;", false);
methodVisitor.visitInsn(POP);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(84, label19);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitInsn(ARETURN);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLocalVariable("cachedImage", "Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;", null, label7, label12, 8);
methodVisitor.visitLocalVariable("img", "Ljava/awt/image/BufferedImage;", null, label8, label12, 9);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier;", null, label0, label20, 0);
methodVisitor.visitLocalVariable("at", "Ljava/awt/geom/AffineTransform;", null, label0, label20, 1);
methodVisitor.visitLocalVariable("width", "D", null, label0, label20, 2);
methodVisitor.visitLocalVariable("height", "D", null, label0, label20, 4);
methodVisitor.visitLocalVariable("c", "Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache;", null, label3, label20, 6);
methodVisitor.visitLocalVariable("it", "Ljava/util/Iterator;", "Ljava/util/Iterator<Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;>;", label4, label20, 7);
methodVisitor.visitLocalVariable("image", "Ljava/awt/image/BufferedImage;", null, label16, label20, 8);
methodVisitor.visitLocalVariable("cachedImage", "Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;", null, label17, label20, 9);
methodVisitor.visitMaxs(6, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "resourceCleaner", "(Ljava/lang/Object;Z)Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(89, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier", "cache", "Ljava/lang/ThreadLocal;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/ThreadLocal", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache", "access$300", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache;)Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(90, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(91, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner", "access$500", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner;Ljava/lang/Object;)Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(93, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner"}, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("owner", "Ljava/lang/Object;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("useCache", "Z", null, label0, label5, 2);
methodVisitor.visitLocalVariable("cleaner", "Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$ResourceCleaner;", null, label2, label5, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$createBufferSurface$2", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(83, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage", "access$600", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("rec$", "Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$createBufferSurface$1", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage", "access$600", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("rec$", "Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$CachedImage;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$new$0", "()Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$Cache", "<init>", "(Lcom/github/weisj/jsvg/rh/util/CachedSurfaceSupplier$1;)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}

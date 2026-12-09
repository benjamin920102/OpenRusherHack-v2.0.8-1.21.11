package rebuild.com.github.weisj.jsvg.rh.attributes.filter;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds.class
public final class LayoutBoundsDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
new Part2(classWriter).emit();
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
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", null, "java/lang/Object", null);
classWriter.visitSource("LayoutBounds.java", null);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "Data", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$1", null, null, ACC_STATIC | ACC_SYNTHETIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags", "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "ComputeFlags", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "transformer", "Ljava/util/function/BiFunction;", "Ljava/util/function/BiFunction<Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;>;", null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, TypePath.fromString("0;"), "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, TypePath.fromString("2;"), "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "additionalFlags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)V", null, null);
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
methodVisitor.visitLineNumber(79, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(80, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "<init>", "(Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$1;)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(81, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "lambda$new$0", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", false), Type.getType("(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;")});
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "transformer", "Ljava/util/function/BiFunction;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(82, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags", "<init>", "(Z)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "additionalFlags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(83, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("bounds", "Ljava/awt/geom/Rectangle2D;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("clipBoundsEscapeInsets", "Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", null, label0, label5, 2);
methodVisitor.visitMaxs(6, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Ljava/util/function/BiFunction;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)V", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Ljava/util/function/BiFunction<Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;>;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)V", null);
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
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, TypePath.fromString("0;"), "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, TypePath.fromString("2;"), "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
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
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(87, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(88, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(89, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "transformer", "Ljava/util/function/BiFunction;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(90, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "additionalFlags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(91, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("transformer", "Ljava/util/function/BiFunction;", "Ljava/util/function/BiFunction<Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;>;", label0, label5, 2);
methodVisitor.visitLocalVariable("flags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", null, label0, label5, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "transform", "(Ljava/util/function/BiFunction;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", "(Ljava/util/function/BiFunction<Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;>;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, TypePath.fromString("0;"), "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, TypePath.fromString("2;"), "Lorg/jetbrains/annotations/NotNull;", false);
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
methodVisitor.visitLineNumber(95, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;Ljava/util/function/BiFunction;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "lambda$transform$1", "(Ljava/util/function/BiFunction;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", false), Type.getType("(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;")});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "additionalFlags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Ljava/util/function/BiFunction;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("newTransformer", "Ljava/util/function/BiFunction;", "Ljava/util/function/BiFunction<Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;>;", label0, label1, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "withFlags", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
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
methodVisitor.visitLineNumber(102, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "transformer", "Ljava/util/function/BiFunction;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "additionalFlags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags", "or", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Ljava/util/function/BiFunction;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("flags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", null, label0, label1, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "resolve", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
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
methodVisitor.visitLineNumber(106, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "transformer", "Ljava/util/function/BiFunction;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "additionalFlags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags", "or", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiFunction", "apply", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("flags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "union", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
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
methodVisitor.visitLineNumber(110, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "lambda$union$2", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", false), Type.getType("(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "transform", "(Ljava/util/function/BiFunction;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("other", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "grow", "(FFLcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(119, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;FF)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "lambda$grow$3", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;FFLcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", false), Type.getType("(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "transform", "(Ljava/util/function/BiFunction;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("horizontal", "F", null, label0, label1, 1);
methodVisitor.visitLocalVariable("vertical", "F", null, label0, label1, 2);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "translate", "(FFLcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(130, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("apply", "(FFLcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "lambda$translate$4", "(FFLcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", false), Type.getType("(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "transform", "(Ljava/util/function/BiFunction;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("dx", "F", null, label0, label1, 1);
methodVisitor.visitLocalVariable("dy", "F", null, label0, label1, 2);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(147, label0);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("LayoutBounds{data=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", transformer=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "transformer", "Ljava/util/function/BiFunction;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitIntInsn(BIPUSH, 125);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(C)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$translate$4", "(FFLcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(131, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "access$100", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;)Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(132, label1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/size/FloatInsets");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(FLOAD, 0);
methodVisitor.visitInsn(FCONST_0);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(133, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(FF)F", false);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitInsn(FCONST_0);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(134, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(FF)F", false);
methodVisitor.visitVarInsn(FLOAD, 0);
methodVisitor.visitInsn(FNEG);
methodVisitor.visitInsn(FCONST_0);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(135, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(FF)F", false);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitInsn(FNEG);
methodVisitor.visitInsn(FCONST_0);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(136, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(FF)F", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/size/FloatInsets", "<init>", "(FFFF)V", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(137, label6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "access$200", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "grow", "(Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(138, label7);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "clipBounds", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(140, label8);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "access$200", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "overhangInsets", "(Ljava/awt/geom/Rectangle2D;Ljava/awt/geom/Rectangle2D;)Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "max", "(Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(141, label9);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "max", "(Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "<init>", "(Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$1;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("dy", "F", null, label0, label10, 0);
methodVisitor.visitLocalVariable("dx", "F", null, label0, label10, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;", null, label0, label10, 2);
methodVisitor.visitLocalVariable("data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, label0, label10, 3);
methodVisitor.visitLocalVariable("flags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", null, label0, label10, 4);
methodVisitor.visitLocalVariable("insets", "Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", null, label1, label10, 5);
methodVisitor.visitLocalVariable("offsetInsets", "Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", null, label6, label10, 6);
methodVisitor.visitLocalVariable("newBounds", "Ljava/awt/geom/Rectangle2D;", null, label7, label10, 7);
methodVisitor.visitLocalVariable("clipBounds", "Ljava/awt/geom/Rectangle2D;", null, label8, label10, 8);
methodVisitor.visitLocalVariable("ins", "Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", null, label9, label10, 9);
methodVisitor.visitMaxs(7, 10);
methodVisitor.visitEnd();
}
}
}
private static final class Part2 implements Opcodes {
final ClassWriter classWriter;
Part2(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$grow$3", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;FFLcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(120, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "access$100", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;)Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(121, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "clipBounds", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(122, label2);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/size/FloatInsets");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/size/FloatInsets", "<init>", "(FFFF)V", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(123, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "access$200", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "grow", "(Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(124, label4);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "overhangInsets", "(Ljava/awt/geom/Rectangle2D;Ljava/awt/geom/Rectangle2D;)Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "min", "(Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(125, label5);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "max", "(Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "<init>", "(Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$1;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("vertical", "F", null, label0, label6, 1);
methodVisitor.visitLocalVariable("horizontal", "F", null, label0, label6, 2);
methodVisitor.visitLocalVariable("data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("flags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", null, label0, label6, 4);
methodVisitor.visitLocalVariable("insets", "Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", null, label1, label6, 5);
methodVisitor.visitLocalVariable("clipBounds", "Ljava/awt/geom/Rectangle2D;", null, label2, label6, 6);
methodVisitor.visitLocalVariable("growInsets", "Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", null, label3, label6, 7);
methodVisitor.visitLocalVariable("newBounds", "Ljava/awt/geom/Rectangle2D;", null, label4, label6, 8);
methodVisitor.visitLocalVariable("ins", "Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", null, label5, label6, 9);
methodVisitor.visitMaxs(6, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$union$2", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(111, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "resolve", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(112, label1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(113, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "access$200", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "access$200", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "createUnion", "(Ljava/awt/geom/Rectangle2D;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(114, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "access$100", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;)Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "access$100", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;)Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "max", "(Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "<init>", "(Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$1;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(112, label4);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("other", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("flags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("otherData", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, label1, label5, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$transform$1", "(Ljava/util/function/BiFunction;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(96, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "transformer", "Ljava/util/function/BiFunction;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiFunction", "apply", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(97, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiFunction", "apply", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data");
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("newTransformer", "Ljava/util/function/BiFunction;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("flags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("newData", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, label1, label2, 4);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$new$0", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(81, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("d", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("f", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}

package rebuild.com.github.weisj.jsvg.rh.nodes.text;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment.class
public final class LayoutGroupSegmentDump implements Opcodes {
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
classWriter.visit(V1_8, ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "<E:Ljava/lang/Object;T:Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer<TE;>;:Lcom/github/weisj/jsvg/rh/nodes/text/CursorContext;>Ljava/lang/Object;Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;", "java/lang/Object", new String[] { "com/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment" });
classWriter.visitSource("LayoutGroupSegment.java", null);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "Accessor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment", "com/github/weisj/jsvg/rh/nodes/text/TextSegment", "RenderableSegment", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment$UseTextLengthForCalculation", "com/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment", "UseTextLengthForCalculation", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;", "TT;", null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "group", "Lcom/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup;", null, null);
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
methodVisitor = classWriter.visitMethod(0, "<init>", "(Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;Lcom/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup;)V", "(TT;Lcom/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup;)V", null);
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
methodVisitor.visitLineNumber(42, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(43, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(44, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "group", "Lcom/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(45, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment;", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment<TE;TT;>;", label0, label4, 0);
methodVisitor.visitLocalVariable("parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;", "TT;", label0, label4, 1);
methodVisitor.visitLocalVariable("group", "Lcom/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup;", null, label0, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isSegmentVisible", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Z", null, null);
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
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/TextContainer", "isVisible", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment;", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment<TE;TT;>;", label0, label1, 0);
methodVisitor.visitLocalVariable("currentContext", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "prepareSegmentForRendering", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;)V", null, null);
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
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "instance", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "font", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", true);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(57, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;");
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/text/CursorContext");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/text/CursorContext", "createLocalCursor", "(ZLcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;)Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(58, label2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "localGlyphAdvancement", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;)Lcom/github/weisj/jsvg/rh/nodes/text/GlyphAdvancement;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "setAdvancement", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphAdvancement;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(60, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "group", "Lcom/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(61, label4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup", "segments", "()Ljava/util/List;", true);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "lambda$prepareSegmentForRendering$0", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", false), Type.getType("(Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V")});
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "lambda$prepareSegmentForRendering$1", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", false), Type.getType("(Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V")});
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(60, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "forEachSegment", "(Ljava/util/List;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/util/function/BiConsumer;Ljava/util/function/BiConsumer;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(66, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;");
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/text/CursorContext");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/text/CursorContext", "cleanUpLocalCursor", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;)V", true);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(67, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment;", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment<TE;TT;>;", label0, label8, 0);
methodVisitor.visitLocalVariable("cursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label0, label8, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label8, 2);
methodVisitor.visitLocalVariable("textOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;", null, label0, label8, 3);
methodVisitor.visitLocalVariable("font", "Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", null, label1, label8, 4);
methodVisitor.visitLocalVariable("localCursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label2, label8, 5);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "localGlyphAdvancement", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;)Lcom/github/weisj/jsvg/rh/nodes/text/GlyphAdvancement;", null, null);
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
methodVisitor.visitLineNumber(71, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "group", "Lcom/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup", "fixedLength", "()Lcom/github/weisj/jsvg/rh/geometry/size/Length;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(72, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(73, label3);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/text/GlyphAdvancement");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment$UseTextLengthForCalculation", "NO", "Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment$UseTextLengthForCalculation;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(74, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "computeTextMetrics", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment$UseTextLengthForCalculation;)Lcom/github/weisj/jsvg/rh/nodes/text/TextMetrics;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(75, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "measureContext", "()Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;");
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/TextContainer", "lengthAdjust", "Lcom/github/weisj/jsvg/rh/attributes/text/LengthAdjust;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphAdvancement", "<init>", "(Lcom/github/weisj/jsvg/rh/nodes/text/TextMetrics;FLcom/github/weisj/jsvg/rh/attributes/text/LengthAdjust;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(73, label6);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(77, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/geometry/size/Length"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "advancement", "()Lcom/github/weisj/jsvg/rh/nodes/text/GlyphAdvancement;", false);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment;", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment<TE;TT;>;", label0, label7, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("cursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label0, label7, 2);
methodVisitor.visitLocalVariable("length", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, label1, label7, 3);
methodVisitor.visitMaxs(5, 4);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "renderSegmentWithoutLayout", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;)V", null, null);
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
methodVisitor.visitLineNumber(83, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "group", "Lcom/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(84, label1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup", "segments", "()Ljava/util/List;", true);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "lambda$renderSegmentWithoutLayout$2", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", false), Type.getType("(Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V")});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/renderer/output/Output;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "lambda$renderSegmentWithoutLayout$3", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", false), Type.getType("(Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(83, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "forEachSegment", "(Ljava/util/List;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/util/function/BiConsumer;Ljava/util/function/BiConsumer;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(95, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment;", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment<TE;TT;>;", label0, label4, 0);
methodVisitor.visitLocalVariable("cursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label4, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "computeTextMetrics", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment$UseTextLengthForCalculation;)Lcom/github/weisj/jsvg/rh/nodes/text/TextMetrics;", null, null);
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
methodVisitor.visitLineNumber(100, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "group", "Lcom/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/TextMetrics", "computeTextMetrics", "(Lcom/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment$UseTextLengthForCalculation;)Lcom/github/weisj/jsvg/rh/nodes/text/TextMetrics;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment;", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment<TE;TT;>;", label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("flag", "Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment$UseTextLengthForCalculation;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "appendTextShape", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", null, null);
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
methodVisitor.visitLineNumber(106, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "instance", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "font", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", true);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(108, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;");
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/text/CursorContext");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/text/CursorContext", "createLocalCursor", "(ZLcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;)Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(109, label2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "localGlyphAdvancement", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;)Lcom/github/weisj/jsvg/rh/nodes/text/GlyphAdvancement;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/GlyphCursor", "setAdvancement", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphAdvancement;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(111, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "group", "Lcom/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(112, label4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/text/TextLayoutGroup", "segments", "()Ljava/util/List;", true);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lcom/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "lambda$appendTextShape$4", "(Lcom/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", false), Type.getType("(Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V")});
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "lambda$appendTextShape$5", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun;Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", false), Type.getType("(Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V")});
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(111, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "forEachSegment", "(Ljava/util/List;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/util/function/BiConsumer;Ljava/util/function/BiConsumer;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(118, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;");
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/text/CursorContext");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/text/CursorContext", "cleanUpLocalCursor", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;)V", true);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(119, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment;", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment<TE;TT;>;", label0, label8, 0);
methodVisitor.visitLocalVariable("cursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label0, label8, 1);
methodVisitor.visitLocalVariable("glyphRun", "Lcom/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun;", null, label0, label8, 2);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label8, 3);
methodVisitor.visitLocalVariable("font", "Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", null, label1, label8, 4);
methodVisitor.visitLocalVariable("localCursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label2, label8, 5);
methodVisitor.visitMaxs(5, 6);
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
methodVisitor = classWriter.visitMethod(ACC_STATIC, "forEachSegment", "(Ljava/util/List;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/util/function/BiConsumer;Ljava/util/function/BiConsumer;)V", "(Ljava/util/List<+Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment;>;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/util/function/BiConsumer<Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;>;Ljava/util/function/BiConsumer<Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;>;)V", null);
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
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, TypePath.fromString("0;*"), "Lorg/jetbrains/annotations/NotNull;", false);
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
methodVisitor.visitLineNumber(125, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/text/TextSegment");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(126, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(127, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/github/weisj/jsvg/rh/nodes/text/TextContainer");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(128, label6);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/NodeRenderer", "setupRenderContext", "(Ljava/lang/Object;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(130, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"com/github/weisj/jsvg/rh/nodes/text/TextSegment", "com/github/weisj/jsvg/rh/renderer/RenderContext"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment");
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(131, label8);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/text/StringTextSegment");
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiConsumer", "accept", "(Ljava/lang/Object;Ljava/lang/Object;)V", true);
Label label9 = new Label();
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(132, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment");
Label label10 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label10);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(133, label11);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment");
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiConsumer", "accept", "(Ljava/lang/Object;Ljava/lang/Object;)V", true);
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(135, label10);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/lang/IllegalStateException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("Unexpected segment ");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/IllegalStateException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(137, label9);
methodVisitor.visitFrame(Opcodes.F_CHOP,2, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(138, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLocalVariable("currentContext", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label4, label9, 6);
methodVisitor.visitLocalVariable("segment", "Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment;", null, label3, label9, 5);
methodVisitor.visitLocalVariable("segments", "Ljava/util/List;", "Ljava/util/List<+Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment;>;", label0, label12, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label12, 1);
methodVisitor.visitLocalVariable("onStringTextSegment", "Ljava/util/function/BiConsumer;", "Ljava/util/function/BiConsumer<Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;>;", label0, label12, 2);
methodVisitor.visitLocalVariable("onRenderableSegment", "Ljava/util/function/BiConsumer;", "Ljava/util/function/BiConsumer<Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;>;", label0, label12, 3);
methodVisitor.visitMaxs(4, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$appendTextShape$5", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun;Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(116, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment", "appendTextShape", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", true);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("localCursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("glyphRun", "Lcom/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("seg", "Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("ctx", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$appendTextShape$4", "(Lcom/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(114, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/text/NullTextOutput", "INSTANCE", "Lcom/github/weisj/jsvg/rh/nodes/text/NullTextOutput;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(115, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer", "layoutGlyphRun", "(Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;)Lcom/github/weisj/jsvg/rh/nodes/text/GlyphRun;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(114, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun", "append", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphRun;)V", false);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("glyphRun", "Lcom/github/weisj/jsvg/rh/nodes/text/MutableGlyphRun;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("localCursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("font", "Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("seg", "Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;", null, label0, label3, 3);
methodVisitor.visitLocalVariable("ctx", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label3, 4);
methodVisitor.visitMaxs(6, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$renderSegmentWithoutLayout$3", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(94, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment", "renderSegmentWithoutLayout", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;)V", true);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("cursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("seg", "Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("ctx", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$renderSegmentWithoutLayout$2", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(87, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;");
methodVisitor.visitTypeInsn(INSTANCEOF, "com/github/weisj/jsvg/rh/nodes/prototype/Renderable");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;");
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/prototype/Renderable");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/prototype/Renderable", "isVisible", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Z", true);
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(88, label2);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(90, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(91, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "instance", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "paintOrder", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;", true);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment", "parent", "Lcom/github/weisj/jsvg/rh/nodes/text/TextContainer;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(92, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/TextContainer", "vectorEffects", "()Ljava/util/Set;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(90, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer", "renderGlyphRun", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;Ljava/util/Set;Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(93, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment;", "Lcom/github/weisj/jsvg/rh/nodes/text/LayoutGroupSegment<TE;TT;>;", label0, label7, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label7, 2);
methodVisitor.visitLocalVariable("seg", "Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;", null, label0, label7, 3);
methodVisitor.visitLocalVariable("ctx", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label7, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$prepareSegmentForRendering$1", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(64, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment", "prepareSegmentForRendering", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;)V", true);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("localCursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("textOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("seg", "Lcom/github/weisj/jsvg/rh/nodes/text/TextSegment$RenderableSegment;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("ctx", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$prepareSegmentForRendering$0", "(Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(63, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/text/GlyphRenderer", "prepareGlyphRun", "(Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("localCursor", "Lcom/github/weisj/jsvg/rh/nodes/text/GlyphCursor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("font", "Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("textOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/TextOutput;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("seg", "Lcom/github/weisj/jsvg/rh/nodes/text/StringTextSegment;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("ctx", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label1, 4);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}

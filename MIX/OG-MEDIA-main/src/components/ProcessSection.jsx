import SectionHeading from './SectionHeading'
import { processSteps } from '../data/content'

function ProcessSection() {
  return (
    <section id="process" className="border-t border-white/6 bg-[#050505] py-24 sm:py-28">
      <div className="mx-auto max-w-7xl px-6 lg:px-8">
        <SectionHeading
          eyebrow="Process"
          title="Four steps. Zero noise."
          description="Simple on the surface. Sharp under the hood. Every phase is designed to move from diagnosis to aggressive scale."
          theme="dark"
          align="center"
        />

        <div className="mt-14 grid gap-6 lg:grid-cols-4">
          {processSteps.map((step) => (
            <div
              key={step.step}
              className="rounded-[1.75rem] border border-white/10 bg-black p-7 shadow-[0_18px_50px_rgba(0,0,0,0.32)]"
            >
              <p className="font-display text-5xl leading-none text-[#39FF14]/75">
                {step.step}
              </p>
              <h3 className="mt-6 font-display text-2xl uppercase tracking-[0.03em] text-white">
                {step.title}
              </h3>
              <p className="mt-4 text-base leading-7 text-zinc-400">
                {step.description}
              </p>
            </div>
          ))}
        </div>
      </div>
    </section>
  )
}

export default ProcessSection
